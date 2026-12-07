package com.lzf.easyfloat.utils;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: InputMethodUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/lzf/easyfloat/utils/f;", "", "<init>", "()V", "Landroid/widget/EditText;", "editText", "", "tag", "", "j", "(Landroid/widget/EditText;Ljava/lang/String;)V", "d", "(Ljava/lang/String;)Lkotlin/Unit;", "f", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final f f92974a = new f();

    private f() {
    }

    public static /* synthetic */ boolean b(EditText editText, String str, View view, MotionEvent motionEvent) {
        h(editText, str, view, motionEvent);
        return false;
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit c() {
        return e(null, 1, null);
    }

    @JvmStatic
    @m
    @JvmOverloads
    public static final Unit d(@m String str) {
        com.lzf.easyfloat.core.d dVarE = com.lzf.easyfloat.core.e.f92913a.e(str);
        if (dVarE == null) {
            return null;
        }
        dVarE.u().flags = 40;
        dVarE.w().updateViewLayout(dVarE.t(), dVarE.u());
        return Unit.f107790a;
    }

    public static /* synthetic */ Unit e(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return d(str);
    }

    public static /* synthetic */ void g(f fVar, EditText editText, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        fVar.f(editText, str);
    }

    private static final boolean h(EditText editText, String str, View view, MotionEvent motionEvent) {
        Intrinsics.p(editText, "$editText");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        j(editText, str);
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final void i(@l EditText editText) {
        Intrinsics.p(editText, "editText");
        k(editText, null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void j(@l final EditText editText, @m String str) {
        Intrinsics.p(editText, "editText");
        com.lzf.easyfloat.core.d dVarE = com.lzf.easyfloat.core.e.f92913a.e(str);
        if (dVarE != null) {
            dVarE.u().flags = 32;
            dVarE.w().updateViewLayout(dVarE.t(), dVarE.u());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lzf.easyfloat.utils.d
            @Override // java.lang.Runnable
            public final void run() {
                f.l(editText);
            }
        }, 100L);
    }

    public static /* synthetic */ void k(EditText editText, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        j(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(EditText editText) {
        Intrinsics.p(editText, "$editText");
        InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.showSoftInput(editText, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void f(@l final EditText editText, @m final String str) {
        Intrinsics.p(editText, "editText");
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.lzf.easyfloat.utils.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                f.b(editText, str, view, motionEvent);
                return false;
            }
        });
    }
}