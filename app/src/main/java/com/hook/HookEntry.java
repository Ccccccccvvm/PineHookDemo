package com.hook;
import android.util.Log;
import top.canyie.pine.Pine;
import top.canyie.pine.PineConfig;
import top.canyie.pine.callback.MethodHook;
import java.lang.reflect.Method;
public class HookEntry {
    private static boolean initialized = false;
    public static void init(ClassLoader classLoader) {
        if (initialized) return;
        initialized = true;

        Log.d("PineHook", "Initializing hooks...");

        PineConfig.debug = true;
        PineConfig.debuggable = true;
        PineConfig.disableHiddenApiPolicy = false; // 禁用Hidden API策略
        PineConfig.disableHiddenApiPolicyForPlatformDomain = false; // 禁用Hidden API策略(Platform域)
        try {

            Class<?> targetClass = classLoader.loadClass("OO0o00.OOOO0");
            Method targetMethod = targetClass.getDeclaredMethod("O0Oo", long.class, java.lang.String[].class);

            Pine.hook(targetMethod, new MethodHook() {
                @Override
                public void beforeCall(Pine.CallFrame callFrame) {
                    Log.d("PineHook", "beforeCall: " + callFrame.args[0]);
                    // 修改参数
//                    callFrame.args[0] = "modified";
                }

                @Override
                public void afterCall(Pine.CallFrame callFrame) {
                    Log.d("PineHook", "afterCall result: " + callFrame.getResult());
                    // 修改返回值
//                    callFrame.setResult("hooked result");
                }
            });

            Log.d("PineHook", "Hook installed successfully");
        } catch (Exception e) {
            Log.e("PineHook", "Hook failed", e);
        }

    }
}
