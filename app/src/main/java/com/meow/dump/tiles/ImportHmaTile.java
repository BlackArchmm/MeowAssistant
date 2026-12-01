package com.meow.dump.tiles;

public class ImportHmaTile extends BaseTile {
    
    @Override
    protected String getScriptPath() {
        return "/data/adb/modules/integrity-box/webroot/common_scripts/hma.sh";
    }
    
    @Override
    protected String getModuleUrl() {
        return "https://github.com/MeowDump/Integrity-Box/releases";
    }
    
    @Override
    protected String getModuleName() {
        return "Import HMA";
    }
}
