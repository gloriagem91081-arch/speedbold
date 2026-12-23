package io.github.gloriagem91081_arch.speedbold;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.widget.TextView;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.regex.Pattern;
public class Main implements IXposedHookLoadPackage {
  private static final Pattern SPEED = Pattern.compile(".*\\d(\\.\\d+)?\\s*(B|KB|MB|GB)/s.*", Pattern.DOTALL);
  public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lp) {
    if (!"com.android.systemui".equals(lp.packageName)) return;
    XposedHelpers.findAndHookMethod(TextView.class, "setText", CharSequence.class, TextView.BufferType.class, new XC_MethodHook() {
      protected void afterHookedMethod(MethodHookParam p) {
        try {
          CharSequence t = (CharSequence) p.args[0];
          if (t == null || !SPEED.matcher(t.toString()).matches()) return;
          TextView tv = (TextView) p.thisObject;
          tv.setTypeface(Typeface.create(Typeface.DEFAULT, 850, false));
        } catch (Throwable ignored) {}
      }
    });
  }
}
