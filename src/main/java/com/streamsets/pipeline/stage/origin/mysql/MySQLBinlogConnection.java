package com.streamsets.pipeline.stage.origin.mysql;

import com.streamsets.pipeline.api.ConfigDef;
import com.streamsets.pipeline.api.ConfigGroups;
import com.streamsets.pipeline.api.ConnectionDef;
import com.streamsets.pipeline.api.ConnectionEngine;

@ConnectionDef(
        label = "MySQL Binlog Connection",
        type = ConnectionDef.Constants.CONNECTION_SELECT_MANUAL,
        description = "MySQL Binlog sample connection description",
        version = 1,
        upgraderDef = "",
        supportedEngines = {ConnectionEngine.COLLECTOR})
@ConfigGroups(value = Groups.class)
public class MySQLBinlogConnection {

    public static final String TYPE = "STREAMSETS_MYSQLBINLOG";

    @ConfigDef(
            required = true,
            type = ConfigDef.Type.STRING,
            defaultValue = "default",
            label = "Connection string",
            group = "MYSQLBINLOG"
    )
    public String connectionString;

}
