package com.meow.dump.tiles;

public class HideLineageTile extends BaseTile {
    
    @Override
    protected String getScriptPath() {
        return "/data/adb/modules/integrity-box/webroot/common_scripts/override_lineage.sh";
    }
    
    @Override
    protected String getModuleUrl() {
        return "https://github.com/MeowDump/Integrity-Box/releases";
    }
    
    @Override
    protected String getModuleName() {
        return "Hide Lineage";
    }
}
