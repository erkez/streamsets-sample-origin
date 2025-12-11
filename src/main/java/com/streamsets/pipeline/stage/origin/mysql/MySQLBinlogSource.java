package com.streamsets.pipeline.stage.origin.mysql;

import com.streamsets.pipeline.api.BatchMaker;
import com.streamsets.pipeline.api.Record;
import com.streamsets.pipeline.api.StageException;
import com.streamsets.pipeline.api.base.BaseSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class MySQLBinlogSource extends BaseSource {
    private static final Logger LOG = LoggerFactory.getLogger(MySQLBinlogSource.class);

    public MySQLBinlogSource(MySQLBinlogSourceConfig config) {

    }

//    public abstract MySQLBinlogSourceConfig getConfig();

    private Thread maxwellThread;
    private ArrayBlockingQueue<Record> queue = new ArrayBlockingQueue<>(1000);

    @Override
    protected List<ConfigIssue> init() {
        List<ConfigIssue> issues = super.init();
        return issues;
    }

    @Override
    public void destroy() {
        if (maxwellThread != null) {
            maxwellThread.interrupt();
            maxwellThread = null;
        }
        super.destroy();
    }

    @Override
    public String produce(String lastSourceOffset, int maxBatchSize, BatchMaker batchMaker) throws StageException {
        String nextSourceOffset = "";
        if (lastSourceOffset != null)
            nextSourceOffset = lastSourceOffset;

        int numRecords = 0;
        while (numRecords < maxBatchSize) try {
            Record record = queue.take();
            nextSourceOffset = record.getHeader().getSourceId();
            batchMaker.addRecord(record);
            numRecords++;
        } catch (InterruptedException e) {
        }
        return nextSourceOffset;
    }
}
