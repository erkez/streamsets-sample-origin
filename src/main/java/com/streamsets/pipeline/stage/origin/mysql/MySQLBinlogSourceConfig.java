package com.streamsets.pipeline.stage.origin.mysql;

import com.streamsets.pipeline.api.*;


public class MySQLBinlogSourceConfig {

    @ConfigDef(
            required = true,
            type = ConfigDef.Type.MODEL,
            connectionType = MySQLBinlogConnection.TYPE,
            defaultValue = ConnectionDef.Constants.CONNECTION_SELECT_MANUAL,
            label = "Connection",
            group = "MYSQLBINLOG",
            displayPosition = -500
    )
    @ValueChooserModel(ConnectionDef.Constants.ConnectionChooserValues.class)
    public String connectionSelection = ConnectionDef.Constants.CONNECTION_SELECT_MANUAL;

    @ConfigDefBean(
            dependencies = {
                    @Dependency(
                            configName = "connectionSelection",
                            triggeredByValues = ConnectionDef.Constants.CONNECTION_SELECT_MANUAL
                    )
            }
    )
    public MySQLBinlogConnection connection = new MySQLBinlogConnection();

}
