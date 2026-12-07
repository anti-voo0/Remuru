package com.androidquery.auth;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import androidx.camera.core.processing.util.e;
import com.androidquery.callback.c;
import java.io.IOException;
import org.apache.http.HttpRequest;

/* JADX INFO: compiled from: GoogleHandle.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.androidquery.auth.a implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccountManager f72757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Account f72758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Activity f72760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Account[] f72762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72763h;

    /* JADX INFO: renamed from: com.androidquery.auth.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GoogleHandle.java */
    private class AsyncTaskC0729b extends AsyncTask<String, String, Bundle> {
        private AsyncTaskC0729b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bundle doInBackground(String... strArr) {
            try {
                return b.this.f72757b.getAuthToken(b.this.f72758c, b.this.f72759d, (Bundle) null, b.this.f72760e, (AccountManagerCallback<Bundle>) null, (Handler) null).getResult();
            } catch (AuthenticatorException e10) {
                com.androidquery.util.a.k(e10);
                return null;
            } catch (OperationCanceledException unused) {
                return null;
            } catch (IOException e11) {
                com.androidquery.util.a.k(e11);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bundle bundle) {
            if (bundle == null || !bundle.containsKey("authtoken")) {
                b bVar = b.this;
                bVar.g(bVar.f72760e, -102, "rejected");
            } else {
                b.this.f72763h = bundle.getString("authtoken");
                b bVar2 = b.this;
                bVar2.k(bVar2.f72760e);
            }
        }
    }

    public b(Activity activity, String str, String str2) {
        str2 = "aq.account".equals(str2) ? t(activity) : str2;
        this.f72760e = activity;
        this.f72759d = str.substring(2);
        this.f72761f = str2;
        this.f72757b = AccountManager.get(activity);
    }

    private void r() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f72760e);
        Account[] accountsByType = this.f72757b.getAccountsByType("com.google");
        this.f72762g = accountsByType;
        int length = accountsByType.length;
        if (length == 1) {
            s(accountsByType[0]);
            return;
        }
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = this.f72762g[i10].name;
        }
        builder.setItems(strArr, this);
        builder.setOnCancelListener(this);
        new com.androidquery.a(this.f72760e).y1(builder.create());
    }

    private void s(Account account) {
        this.f72758c = account;
        new AsyncTaskC0729b().execute(new String[0]);
    }

    public static String t(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString("aq.account", null);
    }

    public static void v(Context context, String str) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString("aq.account", str).commit();
    }

    @Override // com.androidquery.auth.a
    public void b(com.androidquery.callback.a<?, ?> aVar, HttpRequest httpRequest) {
        httpRequest.addHeader("Authorization", "GoogleLogin auth=" + this.f72763h);
    }

    @Override // com.androidquery.auth.a
    protected void c() {
        if (this.f72761f == null) {
            r();
            return;
        }
        for (Account account : this.f72757b.getAccountsByType("com.google")) {
            if (this.f72761f.equals(account.name)) {
                s(account);
                return;
            }
        }
    }

    @Override // com.androidquery.auth.a
    public boolean e() {
        return this.f72763h != null;
    }

    @Override // com.androidquery.auth.a
    public boolean f(com.androidquery.callback.a<?, ?> aVar, c cVar) {
        int iL = cVar.l();
        return iL == 401 || iL == 403;
    }

    @Override // com.androidquery.auth.a
    public String h(String str) {
        StringBuilder sbA = e.a(str, "#");
        sbA.append(this.f72763h);
        return sbA.toString();
    }

    @Override // com.androidquery.auth.a
    public boolean j(com.androidquery.callback.a<?, ?> aVar) {
        this.f72757b.invalidateAuthToken(this.f72758c.type, this.f72763h);
        try {
            String strBlockingGetAuthToken = this.f72757b.blockingGetAuthToken(this.f72758c, this.f72759d, true);
            this.f72763h = strBlockingGetAuthToken;
            com.androidquery.util.a.j("re token", strBlockingGetAuthToken);
        } catch (Exception e10) {
            com.androidquery.util.a.k(e10);
            this.f72763h = null;
        }
        return this.f72763h != null;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        g(this.f72760e, -102, "cancel");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        Account account = this.f72762g[i10];
        com.androidquery.util.a.j("acc", account.name);
        v(this.f72760e, account.name);
        s(account);
    }

    public String u() {
        return this.f72759d;
    }
}