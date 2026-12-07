package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.internal.b0;
import com.google.android.material.textfield.TextInputLayout;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import k5.a;
import kotlin.text.Typography;

/* JADX INFO: compiled from: DateFormatTextWatcher.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class e extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final TextInputLayout f79070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f79071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DateFormat f79072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CalendarConstraints f79073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f79074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f79075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f79076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79077h = 0;

    e(final String str, DateFormat dateFormat, @o0 TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f79071b = str;
        this.f79072c = dateFormat;
        this.f79070a = textInputLayout;
        this.f79073d = calendarConstraints;
        this.f79074e = textInputLayout.getContext().getString(a.m.f105879e1);
        this.f79075f = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.f79066a, str);
            }
        };
    }

    public static void a(e eVar, long j10) {
        eVar.getClass();
        eVar.f79070a.s2(String.format(eVar.f79074e, eVar.g(h.d(j10, null))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.f79070a;
        DateFormat dateFormat = eVar.f79072c;
        Context context = textInputLayout.getContext();
        textInputLayout.s2(context.getString(a.m.X0) + "\n" + String.format(context.getString(a.m.Z0), eVar.g(str)) + "\n" + String.format(context.getString(a.m.Y0), eVar.g(dateFormat.format(new Date(z.v().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(long j10) {
        return new d(this, j10);
    }

    private String g(String str) {
        return str.replace(StringUtil.SPACE, Typography.f108792g);
    }

    @Override // com.google.android.material.internal.b0, android.text.TextWatcher
    public void afterTextChanged(@o0 Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f79071b.length() && editable.length() >= this.f79077h) {
            char cCharAt = this.f79071b.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.b0, android.text.TextWatcher
    public void beforeTextChanged(@o0 CharSequence charSequence, int i10, int i11, int i12) {
        this.f79077h = charSequence.length();
    }

    void d() {
    }

    abstract void e(@q0 Long l10);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.b0, android.text.TextWatcher
    public void onTextChanged(@o0 CharSequence charSequence, int i10, int i11, int i12) {
        this.f79070a.removeCallbacks(this.f79075f);
        this.f79070a.removeCallbacks(this.f79076g);
        this.f79070a.s2(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f79071b.length()) {
            return;
        }
        try {
            Date date = this.f79072c.parse(charSequence.toString());
            this.f79070a.s2(null);
            long time = date.getTime();
            if (this.f79073d.g().v0(time) && this.f79073d.q(time)) {
                e(Long.valueOf(date.getTime()));
                return;
            }
            d dVar = new d(this, time);
            this.f79076g = dVar;
            f(this.f79070a, dVar);
        } catch (ParseException unused) {
            f(this.f79070a, this.f79075f);
        }
    }
}