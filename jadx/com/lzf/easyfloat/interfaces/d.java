package com.lzf.easyfloat.interfaces;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: OnFloatCallbacks.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lzf/easyfloat/interfaces/d;", "", "", "isCreated", "", "msg", "Landroid/view/View;", "view", "", "c", "(ZLjava/lang/String;Landroid/view/View;)V", "f", "(Landroid/view/View;)V", "b", "dismiss", "()V", "Landroid/view/MotionEvent;", "event", "d", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "e", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface d {
    void a(@l View view);

    void b(@l View view);

    void c(boolean z10, @m String str, @m View view);

    void d(@l View view, @l MotionEvent motionEvent);

    void dismiss();

    void e(@l View view, @l MotionEvent motionEvent);

    void f(@l View view);
}