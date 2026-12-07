package com.lzf.easyfloat.utils;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.widget.BaseSwitchView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import qd.l;
import qd.m;
import w7.b;
import w7.d;

/* JADX INFO: compiled from: DragUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018JM\u0010\u001d\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJC\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010,¨\u00063"}, d2 = {"Lcom/lzf/easyfloat/utils/c;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "event", "", "progress", "Lcom/lzf/easyfloat/interfaces/h;", "listener", "", "layoutId", "", "r", "(Landroid/view/MotionEvent;FLcom/lzf/easyfloat/interfaces/h;I)V", "t", "(I)V", "Ly7/a;", "showPattern", "Lcom/lzf/easyfloat/interfaces/c;", "appFloatAnimator", "u", "(ILy7/a;Lcom/lzf/easyfloat/interfaces/c;)V", "c", "()Lkotlin/Unit;", "d", "slideOffset", "start", "end", "p", "(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;IFFF)V", "i", "(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;ILy7/a;Lcom/lzf/easyfloat/interfaces/c;)V", "", "b", "Ljava/lang/String;", "ADD_TAG", "CLOSE_TAG", "Lcom/lzf/easyfloat/widget/BaseSwitchView;", "Lcom/lzf/easyfloat/widget/BaseSwitchView;", "addView", "e", "closeView", "f", "F", "downX", "g", "I", "screenWidth", "h", "offset", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private static BaseSwitchView f92960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private static BaseSwitchView f92961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static float f92962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f92963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static float f92964h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f92958b = "ADD_TAG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final String f92959c = "CLOSE_TAG";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final c f92957a = new c();

    /* JADX INFO: compiled from: DragUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a$a;", "Lcom/lzf/easyfloat/interfaces/a;", "", "<anonymous>", "(Lcom/lzf/easyfloat/interfaces/a$a;)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function1<a.C0988a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f92965b = new a(1);

        /* JADX INFO: renamed from: com.lzf.easyfloat.utils.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragUtils.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, d2 = {"<anonymous>", "", "isCreated", "", "<anonymous parameter 1>", "", "view", "Landroid/view/View;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0989a extends Lambda implements Function3<Boolean, String, View, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0989a f92966b = new C0989a(3);

            C0989a() {
                super(3);
            }

            public final void d(boolean z10, @m String str, @m View view) {
                if (!z10 || view == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() > 0) {
                    View childAt = viewGroup.getChildAt(0);
                    if (childAt instanceof BaseSwitchView) {
                        BaseSwitchView baseSwitchView = (BaseSwitchView) childAt;
                        c.f92960d = baseSwitchView;
                        baseSwitchView.setTranslationX(baseSwitchView.getWidth());
                        baseSwitchView.setTranslationY(baseSwitchView.getWidth());
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Boolean bool, String str, View view) {
                d(bool.booleanValue(), str, view);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: DragUtils.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
        static final class b extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f92967b = new b(0);

            b() {
                super(0);
            }

            public final void d() {
                c.f92960d = null;
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                c.f92960d = null;
                return Unit.f107790a;
            }
        }

        a() {
            super(1);
        }

        public final void d(@l a.C0988a registerCallback) {
            Intrinsics.p(registerCallback, "$this$registerCallback");
            registerCallback.a(C0989a.f92966b);
            registerCallback.b(b.f92967b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a.C0988a c0988a) {
            d(c0988a);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DragUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/lzf/easyfloat/interfaces/a$a;", "Lcom/lzf/easyfloat/interfaces/a;", "", "<anonymous>", "(Lcom/lzf/easyfloat/interfaces/a$a;)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function1<a.C0988a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f92968b = new b(1);

        /* JADX INFO: compiled from: DragUtils.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, d2 = {"<anonymous>", "", "isCreated", "", "<anonymous parameter 1>", "", "view", "Landroid/view/View;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        static final class a extends Lambda implements Function3<Boolean, String, View, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f92969b = new a(3);

            a() {
                super(3);
            }

            public final void d(boolean z10, @m String str, @m View view) {
                if (!z10 || view == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() > 0) {
                    View childAt = viewGroup.getChildAt(0);
                    if (childAt instanceof BaseSwitchView) {
                        c.f92961e = (BaseSwitchView) childAt;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Boolean bool, String str, View view) {
                d(bool.booleanValue(), str, view);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: com.lzf.easyfloat.utils.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragUtils.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0990b extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0990b f92970b = new C0990b(0);

            C0990b() {
                super(0);
            }

            public final void d() {
                c.f92961e = null;
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                c.f92961e = null;
                return Unit.f107790a;
            }
        }

        b() {
            super(1);
        }

        public final void d(@l a.C0988a registerCallback) {
            Intrinsics.p(registerCallback, "$this$registerCallback");
            registerCallback.a(a.f92969b);
            registerCallback.b(C0990b.f92970b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a.C0988a c0988a) {
            d(c0988a);
            return Unit.f107790a;
        }
    }

    private c() {
    }

    private final Unit c() {
        return b.C1334b.g(w7.b.f119432a, "ADD_TAG", false, 2, null);
    }

    private final Unit d() {
        return b.C1334b.g(w7.b.f119432a, "CLOSE_TAG", false, 2, null);
    }

    public static void j(c cVar, MotionEvent motionEvent, com.lzf.easyfloat.interfaces.h hVar, int i10, y7.a aVar, com.lzf.easyfloat.interfaces.c cVar2, int i11, Object obj) throws Exception {
        if ((i11 & 2) != 0) {
            hVar = null;
        }
        com.lzf.easyfloat.interfaces.h hVar2 = hVar;
        if ((i11 & 4) != 0) {
            i10 = d.C1335d.f119471b;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            aVar = y7.a.CURRENT_ACTIVITY;
        }
        y7.a aVar2 = aVar;
        if ((i11 & 16) != 0) {
            cVar2 = new x7.c();
        }
        cVar.i(motionEvent, hVar2, i12, aVar2, cVar2);
    }

    public static /* synthetic */ void q(c cVar, MotionEvent motionEvent, com.lzf.easyfloat.interfaces.h hVar, int i10, float f10, float f11, float f12, int i11, Object obj) throws Exception {
        if ((i11 & 2) != 0) {
            hVar = null;
        }
        com.lzf.easyfloat.interfaces.h hVar2 = hVar;
        if ((i11 & 4) != 0) {
            i10 = d.C1335d.f119470a;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            f10 = -1.0f;
        }
        float f13 = f10;
        if ((i11 & 16) != 0) {
            f11 = 0.1f;
        }
        float f14 = f11;
        if ((i11 & 32) != 0) {
            f12 = 0.5f;
        }
        cVar.p(motionEvent, hVar2, i12, f13, f14, f12);
    }

    private final void r(MotionEvent motionEvent, float f10, com.lzf.easyfloat.interfaces.h hVar, int i10) throws Exception {
        BaseSwitchView baseSwitchView = f92960d;
        if (baseSwitchView != null) {
            baseSwitchView.b(motionEvent, hVar);
            float f11 = 1 - f10;
            baseSwitchView.setTranslationX(baseSwitchView.getWidth() * f11);
            baseSwitchView.setTranslationY(baseSwitchView.getWidth() * f11);
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            c();
        } else {
            t(i10);
        }
    }

    static /* synthetic */ void s(c cVar, MotionEvent motionEvent, float f10, com.lzf.easyfloat.interfaces.h hVar, int i10, int i11, Object obj) throws Exception {
        if ((i11 & 4) != 0) {
            hVar = null;
        }
        cVar.r(motionEvent, f10, hVar, i10);
    }

    private final void t(int i10) throws Exception {
        b.C1334b c1334b = w7.b.f119432a;
        if (c1334b.z("ADD_TAG")) {
            return;
        }
        b.a aVarR = c1334b.R(g.f92975a.i());
        b.a.A(aVarR, i10, null, 2, null);
        aVarR.G(y7.a.CURRENT_ACTIVITY);
        aVarR.I("ADD_TAG");
        aVarR.p(false);
        aVarR.H(y7.b.BOTTOM);
        b.a.u(aVarR, 8388693, 0, 0, 6, null);
        aVarR.h(null);
        aVarR.e(a.f92965b);
        aVarR.J();
    }

    private final void u(int i10, y7.a aVar, com.lzf.easyfloat.interfaces.c cVar) throws Exception {
        b.C1334b c1334b = w7.b.f119432a;
        if (c1334b.z("CLOSE_TAG")) {
            return;
        }
        b.a aVarR = c1334b.R(g.f92975a.i());
        b.a.A(aVarR, i10, null, 2, null);
        aVarR.G(aVar);
        b.a.F(aVarR, true, false, 2, null);
        aVarR.I("CLOSE_TAG");
        aVarR.H(y7.b.BOTTOM);
        b.a.u(aVarR, 80, 0, 0, 6, null);
        aVarR.h(cVar);
        aVarR.e(b.f92968b);
        aVarR.J();
    }

    @JvmOverloads
    public final void e(@l MotionEvent event) throws Exception {
        Intrinsics.p(event, "event");
        j(this, event, null, 0, null, null, 30, null);
    }

    @JvmOverloads
    public final void f(@l MotionEvent event, @m com.lzf.easyfloat.interfaces.h hVar) throws Exception {
        Intrinsics.p(event, "event");
        j(this, event, hVar, 0, null, null, 28, null);
    }

    @JvmOverloads
    public final void g(@l MotionEvent event, @m com.lzf.easyfloat.interfaces.h hVar, int i10) throws Exception {
        Intrinsics.p(event, "event");
        j(this, event, hVar, i10, null, null, 24, null);
    }

    @JvmOverloads
    public final void h(@l MotionEvent event, @m com.lzf.easyfloat.interfaces.h hVar, int i10, @l y7.a showPattern) throws Exception {
        Intrinsics.p(event, "event");
        Intrinsics.p(showPattern, "showPattern");
        j(this, event, hVar, i10, showPattern, null, 16, null);
    }

    @JvmOverloads
    public final void i(@l MotionEvent event, @m com.lzf.easyfloat.interfaces.h hVar, int i10, @l y7.a showPattern, @m com.lzf.easyfloat.interfaces.c cVar) throws Exception {
        Intrinsics.p(event, "event");
        Intrinsics.p(showPattern, "showPattern");
        u(i10, showPattern, cVar);
        BaseSwitchView baseSwitchView = f92961e;
        if (baseSwitchView != null) {
            baseSwitchView.b(event, hVar);
        }
        if (event.getAction() == 1 || event.getAction() == 3) {
            d();
        }
    }

    @JvmOverloads
    public final void k(@m MotionEvent motionEvent) throws Exception {
        q(this, motionEvent, null, 0, 0.0f, 0.0f, 0.0f, 62, null);
    }

    @JvmOverloads
    public final void l(@m MotionEvent motionEvent, @m com.lzf.easyfloat.interfaces.h hVar) throws Exception {
        q(this, motionEvent, hVar, 0, 0.0f, 0.0f, 0.0f, 60, null);
    }

    @JvmOverloads
    public final void m(@m MotionEvent motionEvent, @m com.lzf.easyfloat.interfaces.h hVar, int i10) throws Exception {
        q(this, motionEvent, hVar, i10, 0.0f, 0.0f, 0.0f, 56, null);
    }

    @JvmOverloads
    public final void n(@m MotionEvent motionEvent, @m com.lzf.easyfloat.interfaces.h hVar, int i10, float f10) throws Exception {
        q(this, motionEvent, hVar, i10, f10, 0.0f, 0.0f, 48, null);
    }

    @JvmOverloads
    public final void o(@m MotionEvent motionEvent, @m com.lzf.easyfloat.interfaces.h hVar, int i10, float f10, float f11) throws Exception {
        q(this, motionEvent, hVar, i10, f10, f11, 0.0f, 32, null);
    }

    @JvmOverloads
    public final void p(@m MotionEvent motionEvent, @m com.lzf.easyfloat.interfaces.h hVar, int i10, float f10, float f11, float f12) throws Exception {
        if (motionEvent == null) {
            return;
        }
        if (f10 != -1.0f) {
            if (f10 >= f11) {
                r(motionEvent, Math.min((f10 - f11) / (f12 - f11), 1.0f), hVar, i10);
                return;
            } else {
                c();
                return;
            }
        }
        f92963g = com.lzf.easyfloat.utils.b.f92955a.f(g.f92975a.i());
        f92964h = motionEvent.getRawX() / f92963g;
        int action = motionEvent.getAction();
        if (action == 0) {
            f92962f = motionEvent.getRawX();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (f92962f < f92963g * f11) {
                    float f13 = f92964h;
                    if (f13 >= f11) {
                        r(motionEvent, Math.min((f13 - f11) / (f12 - f11), 1.0f), hVar, i10);
                        return;
                    }
                }
                c();
                return;
            }
            if (action != 3) {
                return;
            }
        }
        f92962f = 0.0f;
        r(motionEvent, f92964h, hVar, i10);
    }
}