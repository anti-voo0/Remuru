package e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.Iterator;

/* JADX INFO: compiled from: AirdroidInputMethodUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f96553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f96554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f96555d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SharedPreferences f96558g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96552a = "com.sand.airdroid/.vnc.RemoteInputMethodService";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f96556e = "airdroid_input_method";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f96557f = "default_input_method_id";

    public a(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        this.f96555d = context;
        this.f96558g = context.getSharedPreferences("airdroid_input_method", 0);
    }

    public boolean a() {
        if (d()) {
            return h();
        }
        e();
        return g();
    }

    public String b() {
        String id2;
        Context context = this.f96555d;
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.f96556e, 0);
        Iterator<InputMethodInfo> it = ((InputMethodManager) this.f96555d.getSystemService("input_method")).getEnabledInputMethodList().iterator();
        while (true) {
            id2 = "com.sand.airdroid/.vnc.RemoteInputMethodService";
            if (!it.hasNext()) {
                break;
            }
            InputMethodInfo next = it.next();
            if (next.getId() != "com.sand.airdroid/.vnc.RemoteInputMethodService") {
                id2 = next.getId();
                break;
            }
        }
        return sharedPreferences.getString(this.f96557f, id2);
    }

    public String c() {
        return Settings.Secure.getString(this.f96555d.getContentResolver(), "default_input_method");
    }

    public boolean d() {
        return c().equals("com.sand.airdroid/.vnc.RemoteInputMethodService");
    }

    public String e() {
        String strC = c();
        this.f96554c = strC;
        if (strC.equals("com.sand.airdroid/.vnc.RemoteInputMethodService")) {
            return null;
        }
        SharedPreferences.Editor editorEdit = this.f96558g.edit();
        editorEdit.putString(this.f96557f, this.f96554c);
        editorEdit.commit();
        return this.f96554c;
    }

    public void f(EditText editText) {
        b.c(this.f96555d, editText);
    }

    public boolean g() {
        String strC = c();
        this.f96554c = strC;
        if (strC.equals("com.sand.airdroid/.vnc.RemoteInputMethodService")) {
            return true;
        }
        return b.d("com.sand.airdroid/.vnc.RemoteInputMethodService");
    }

    public boolean h() {
        String strB = b();
        this.f96553b = strB;
        return b.d(strB);
    }

    public void i() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f96555d.getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }
}