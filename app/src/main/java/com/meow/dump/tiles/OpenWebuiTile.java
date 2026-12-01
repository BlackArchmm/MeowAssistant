package com.meow.dump.tiles;

public class OpenWebuiTile extends BaseTile {
    
    @Override
    protected String getScriptPath() {
        return "na:Open WebUI no existe en Integrity Box v49. Ábrela desde Magisk";
    }
    
    @Override
    protected String getModuleUrl() {
        return "https://github.com/MeowDump/Integrity-Box/releases";
    }
    
    @Override
    protected String getModuleName() {
        return "Open WebUI";
    }
}
