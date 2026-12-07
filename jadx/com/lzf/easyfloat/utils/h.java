package com.lzf.easyfloat.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u001d\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/lzf/easyfloat/utils/h;", "", "<init>", "()V", "msg", "", "e", "(Ljava/lang/Object;)V", "g", "a", "i", "c", "", "tag", "f", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "b", "j", "d", "Ljava/lang/String;", "", "Z", "logEnable", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f92981c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static String f92980b = "EasyFloat--->";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final h f92979a = new h();

    private h() {
    }

    public final void a(@l Object msg) {
        Intrinsics.p(msg, "msg");
        b(f92980b, msg.toString());
    }

    public final void b(@l String tag, @l String msg) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(msg, "msg");
    }

    public final void c(@l Object msg) {
        Intrinsics.p(msg, "msg");
        d(f92980b, msg.toString());
    }

    public final void d(@l String tag, @l String msg) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(msg, "msg");
    }

    public final void e(@l Object msg) {
        Intrinsics.p(msg, "msg");
        f(f92980b, msg.toString());
    }

    public final void f(@l String tag, @l String msg) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(msg, "msg");
    }

    public final void g(@l Object msg) {
        Intrinsics.p(msg, "msg");
        h(f92980b, msg.toString());
    }

    public final void h(@l String tag, @l String msg) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(msg, "msg");
    }

    public final void i(@l Object msg) {
        Intrinsics.p(msg, "msg");
        j(f92980b, msg.toString());
    }

    public final void j(@l String tag, @l String msg) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(msg, "msg");
    }
}