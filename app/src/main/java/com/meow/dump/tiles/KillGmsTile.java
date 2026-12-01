package com.meow.dump.tiles;

public class KillGmsTile extends BaseTile {
    
    @Override
    protected String getScriptPath() {
        return "cmd:am force-stop com.google.android.gms; am force-stop com.android.vending";
    }
    
    @Override
    protected String getModuleUrl() {
        return "https://github.com/MeowDump/Integrity-Box/releases";
    }
    
    @Override
    protected String getModuleName() {
        return "Kill GMS";
    }
}
