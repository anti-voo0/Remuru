package com.lzf.easyfloat.interfaces;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FloatCallbacks.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u00020\u00062\u001b\u0010\b\u001a\u0017\u0012\b\u0012\u00060\u0005R\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nR&\u0010\b\u001a\u00060\u0005R\u00020\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/lzf/easyfloat/interfaces/a$a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "b", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lcom/lzf/easyfloat/interfaces/a$a;", "()Lcom/lzf/easyfloat/interfaces/a$a;", "c", "(Lcom/lzf/easyfloat/interfaces/a$a;)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0988a f92946a;

    /* JADX INFO: renamed from: com.lzf.easyfloat.interfaces.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatCallbacks.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\b2\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0017\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u0018\u0010\u000eR@\u0010\u001d\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000bR0\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u000eR0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\u000eR*\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0012R6\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0016R6\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010\u0016R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001e\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\u000e¨\u00066"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a$a;", "", "<init>", "(Lcom/lzf/easyfloat/interfaces/a;)V", "Lkotlin/Function3;", "", "", "Landroid/view/View;", "", "action", "a", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function1;", "t", "(Lkotlin/jvm/functions/Function1;)V", "l", "Lkotlin/Function0;", "b", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "u", "(Lkotlin/jvm/functions/Function2;)V", "c", "d", "Lkotlin/jvm/functions/Function3;", "e", "()Lkotlin/jvm/functions/Function3;", "m", "createdResult", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "r", "show", "i", "q", "hide", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "n", "dismiss", "Lkotlin/jvm/functions/Function2;", "k", "()Lkotlin/jvm/functions/Function2;", "s", "touchEvent", "g", "o", "drag", "h", "p", "dragEnd", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class C0988a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @m
        private Function3<? super Boolean, ? super String, ? super View, Unit> f92947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private Function1<? super View, Unit> f92948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @m
        private Function1<? super View, Unit> f92949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @m
        private Function0<Unit> f92950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @m
        private Function2<? super View, ? super MotionEvent, Unit> f92951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @m
        private Function2<? super View, ? super MotionEvent, Unit> f92952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @m
        private Function1<? super View, Unit> f92953g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ a f92954h;

        public C0988a(a this$0) {
            Intrinsics.p(this$0, "this$0");
            this.f92954h = this$0;
        }

        public final void a(@l Function3<? super Boolean, ? super String, ? super View, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92947a = action;
        }

        public final void b(@l Function0<Unit> action) {
            Intrinsics.p(action, "action");
            this.f92950d = action;
        }

        public final void c(@l Function2<? super View, ? super MotionEvent, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92952f = action;
        }

        public final void d(@l Function1<? super View, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92953g = action;
        }

        @m
        public final Function3<Boolean, String, View, Unit> e() {
            return this.f92947a;
        }

        @m
        public final Function0<Unit> f() {
            return this.f92950d;
        }

        @m
        public final Function2<View, MotionEvent, Unit> g() {
            return this.f92952f;
        }

        @m
        public final Function1<View, Unit> h() {
            return this.f92953g;
        }

        @m
        public final Function1<View, Unit> i() {
            return this.f92949c;
        }

        @m
        public final Function1<View, Unit> j() {
            return this.f92948b;
        }

        @m
        public final Function2<View, MotionEvent, Unit> k() {
            return this.f92951e;
        }

        public final void l(@l Function1<? super View, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92949c = action;
        }

        public final void m(@m Function3<? super Boolean, ? super String, ? super View, Unit> function3) {
            this.f92947a = function3;
        }

        public final void n(@m Function0<Unit> function0) {
            this.f92950d = function0;
        }

        public final void o(@m Function2<? super View, ? super MotionEvent, Unit> function2) {
            this.f92952f = function2;
        }

        public final void p(@m Function1<? super View, Unit> function1) {
            this.f92953g = function1;
        }

        public final void q(@m Function1<? super View, Unit> function1) {
            this.f92949c = function1;
        }

        public final void r(@m Function1<? super View, Unit> function1) {
            this.f92948b = function1;
        }

        public final void s(@m Function2<? super View, ? super MotionEvent, Unit> function2) {
            this.f92951e = function2;
        }

        public final void t(@l Function1<? super View, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92948b = action;
        }

        public final void u(@l Function2<? super View, ? super MotionEvent, Unit> action) {
            Intrinsics.p(action, "action");
            this.f92951e = action;
        }
    }

    @l
    public final C0988a a() {
        C0988a c0988a = this.f92946a;
        if (c0988a != null) {
            return c0988a;
        }
        Intrinsics.S("builder");
        throw null;
    }

    public final void b(@l Function1<? super C0988a, Unit> builder) {
        Intrinsics.p(builder, "builder");
        C0988a c0988a = new C0988a(this);
        builder.invoke(c0988a);
        this.f92946a = c0988a;
    }

    public final void c(@l C0988a c0988a) {
        Intrinsics.p(c0988a, "<set-?>");
        this.f92946a = c0988a;
    }
}