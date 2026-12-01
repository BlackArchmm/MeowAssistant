package com.meow.dump.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class ScriptExecutor {
    
    public static final String SCRIPT_KILL_APP = "/data/adb/modules/QuiteKill/QuiteKill.sh";
    public static final String SCRIPT_PIF = "/data/adb/modules/integrity-box/action.sh";
    public static final String SCRIPT_KILL_GMS = "cmd:am force-stop com.google.android.gms; am force-stop com.android.vending";
    public static final String SCRIPT_KEYBOX = "/data/adb/modules/integrity-box/webroot/common_scripts/key.sh";
    public static final String SCRIPT_REFRESH_TARGET = "na:Refresh Target no existe en Integrity Box v49. Usa el botón de Acción";
    public static final String SCRIPT_IMPORT_HMA = "/data/adb/modules/integrity-box/webroot/common_scripts/hma.sh";
    public static final String SCRIPT_HIDE_LINEAGE = "/data/adb/modules/integrity-box/webroot/common_scripts/override_lineage.sh";
    public static final String SCRIPT_OPEN_WEBUI = "na:Open WebUI no existe en Integrity Box v49. Ábrela desde Magisk";
    
    public static final String URL_QUITEKILL = "https://github.com/MeowDump/QuietKill/releases";
    public static final String URL_PIF = "https://github.com/MeowDump/Integrity-Box/releases";
    
    public interface ExecutionCallback {
        void onSuccess(String output);
        void onError(String error);
        void onModuleMissing(String moduleUrl);
    }
    
    public static void executeScript(final Context context, final String scriptPath, final String moduleUrl, final ExecutionCallback callback) {
        if (!RootUtils.hasRootAccess()) {
            callback.onError("Please grant Root access");
            return;
        }
        
        // "na:<msg>" = función que ya no existe en Integrity Box v49
        if (scriptPath.startsWith("na:")) {
            callback.onError(scriptPath.substring(3));
            return;
        }

        // "cmd:<shell>" = comando directo, sin script en el módulo
        final boolean inline = scriptPath.startsWith("cmd:");

        if (!inline) {
            if (!RootUtils.fileExists(scriptPath)) {
                callback.onModuleMissing(moduleUrl);
                return;
            }

            if (!RootUtils.isExecutable(scriptPath)) {
                RootUtils.makeExecutable(scriptPath);
            }
        }

        final String command = inline ? scriptPath.substring(4) : "sh " + scriptPath;

        new Thread(new Runnable() {
            public void run() {
                final RootUtils.CommandResult result = RootUtils.runCommand(command);
                
                if (context instanceof Activity) {
                    final Activity activity = (Activity) context;
                    activity.runOnUiThread(new Runnable() {
                        public void run() {
                            if (result.isSuccess()) {
                                callback.onSuccess(result.getOutput());
                            } else {
                                callback.onError(result.getError());
                            }
                        }
                    });
                }
            }
        }).start();
    }
    
    public static void showToast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
    
    public static void openUrl(Context context, String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        context.startActivity(intent);
    }
}
