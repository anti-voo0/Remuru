package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.f2;
import androidx.core.view.y1;
import androidx.fragment.app.f;
import androidx.fragment.app.i1;
import androidx.fragment.app.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\b%&'#()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ9\u0010\u0015\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$¨\u0006,"}, d2 = {"Landroidx/fragment/app/f;", "Landroidx/fragment/app/i1;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/i1$d;", "operations", "", "K", "(Ljava/util/List;)V", "Landroidx/fragment/app/f$b;", "animationInfos", "F", "Landroidx/fragment/app/f$h;", "transitionInfos", "", "isPop", "firstOut", "lastIn", "H", "(Ljava/util/List;ZLandroidx/fragment/app/i1$d;Landroidx/fragment/app/i1$d;)V", "Landroidx/collection/a;", "", "Landroid/view/View;", "", "names", "J", "(Landroidx/collection/a;Ljava/util/Collection;)V", "", "namedViews", "view", "I", "(Ljava/util/Map;Landroid/view/View;)V", "d", "(Ljava/util/List;Z)V", "a", "b", "c", "e", "f", "g", "h", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1176:1\n288#2,2:1177\n533#2,6:1179\n1360#2:1185\n1446#2,5:1186\n819#2:1191\n847#2,2:1192\n766#2:1194\n857#2,2:1195\n1789#2,3:1197\n1726#2,3:1200\n1855#2,2:1203\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController\n*L\n55#1:1177,2\n61#1:1179,6\n120#1:1185\n120#1:1186,5\n193#1:1191\n193#1:1192,2\n196#1:1194\n196#1:1195,2\n200#1:1197,3\n358#1:1200,3\n369#1:1203,2\n*E\n"})
public final class f extends i1 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/f$a;", "Landroidx/fragment/app/i1$b;", "Landroidx/fragment/app/f$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "", "d", "(Landroid/view/ViewGroup;)V", "c", "Landroidx/fragment/app/f$b;", "h", "()Landroidx/fragment/app/f$b;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class a extends i1.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final b f46225d;

        /* JADX INFO: renamed from: androidx.fragment.app.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"androidx/fragment/app/f$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class AnimationAnimationListenerC0400a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i1.d f46226a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f46227b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f46228c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f46229d;

            AnimationAnimationListenerC0400a(i1.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f46226a = dVar;
                this.f46227b = viewGroup;
                this.f46228c = view;
                this.f46229d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup container, View view, a this$0) {
                Intrinsics.p(container, "$container");
                Intrinsics.p(this$0, "this$0");
                container.endViewTransition(view);
                this$0.h().a().e(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@qd.l Animation animation) {
                Intrinsics.p(animation, "animation");
                final ViewGroup viewGroup = this.f46227b;
                final View view = this.f46228c;
                final a aVar = this.f46229d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.a.AnimationAnimationListenerC0400a.b(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46226a);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@qd.l Animation animation) {
                Intrinsics.p(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@qd.l Animation animation) {
                Intrinsics.p(animation, "animation");
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46226a);
                }
            }
        }

        public a(@qd.l b animationInfo) {
            Intrinsics.p(animationInfo, "animationInfo");
            this.f46225d = animationInfo;
        }

        @Override // androidx.fragment.app.i1.b
        public void c(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            i1.d dVarA = this.f46225d.a();
            View view = dVarA.h().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.f46225d.a().e(this);
            if (FragmentManager.b1(2)) {
                dVarA.toString();
            }
        }

        @Override // androidx.fragment.app.i1.b
        public void d(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            if (this.f46225d.b()) {
                this.f46225d.a().e(this);
                return;
            }
            Context context = container.getContext();
            i1.d dVarA = this.f46225d.a();
            View view = dVarA.h().mView;
            b bVar = this.f46225d;
            Intrinsics.o(context, "context");
            v.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f46395a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (dVarA.g() != i1.d.b.REMOVED) {
                view.startAnimation(animation);
                this.f46225d.a().e(this);
                return;
            }
            container.startViewTransition(view);
            v.b bVar2 = new v.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0400a(dVarA, container, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.b1(2)) {
                dVarA.toString();
            }
        }

        @qd.l
        public final b h() {
            return this.f46225d;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/fragment/app/f$b;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/i1$d;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/i1$d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/v$a;", "c", "(Landroid/content/Context;)Landroidx/fragment/app/v$a;", "b", "Z", "isAnimLoaded", "d", "Landroidx/fragment/app/v$a;", "animation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b extends C0401f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f46230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private v.a f46232d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l i1.d operation, boolean z10) {
            super(operation);
            Intrinsics.p(operation, "operation");
            this.f46230b = z10;
        }

        @qd.m
        public final v.a c(@qd.l Context context) {
            Intrinsics.p(context, "context");
            if (this.f46231c) {
                return this.f46232d;
            }
            v.a aVarB = v.b(context, a().h(), a().g() == i1.d.b.VISIBLE, this.f46230b);
            this.f46232d = aVarB;
            this.f46231c = true;
            return aVarB;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/f$c;", "Landroidx/fragment/app/i1$b;", "Landroidx/fragment/app/f$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/m;", "backEvent", "e", "(Landroidx/activity/m;Landroid/view/ViewGroup;)V", "d", "c", "Landroidx/fragment/app/f$b;", "i", "()Landroidx/fragment/app/f$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "h", "()Landroid/animation/AnimatorSet;", "j", "(Landroid/animation/AnimatorSet;)V", "animator", "", "b", "()Z", "isSeekingSupported", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class c extends i1.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final b f46233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private AnimatorSet f46234e;

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/fragment/app/f$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f46235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f46236b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f46237c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i1.d f46238d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f46239e;

            a(ViewGroup viewGroup, View view, boolean z10, i1.d dVar, c cVar) {
                this.f46235a = viewGroup;
                this.f46236b = view;
                this.f46237c = z10;
                this.f46238d = dVar;
                this.f46239e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@qd.l Animator anim) {
                Intrinsics.p(anim, "anim");
                this.f46235a.endViewTransition(this.f46236b);
                if (this.f46237c || this.f46238d.g() == i1.d.b.GONE) {
                    i1.d.b bVarG = this.f46238d.g();
                    View viewToAnimate = this.f46236b;
                    Intrinsics.o(viewToAnimate, "viewToAnimate");
                    bVarG.b(viewToAnimate, this.f46235a);
                }
                this.f46239e.i().a().e(this.f46239e);
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46238d);
                }
            }
        }

        public c(@qd.l b animatorInfo) {
            Intrinsics.p(animatorInfo, "animatorInfo");
            this.f46233d = animatorInfo;
        }

        @Override // androidx.fragment.app.i1.b
        public boolean b() {
            return true;
        }

        @Override // androidx.fragment.app.i1.b
        public void c(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            AnimatorSet animatorSet = this.f46234e;
            if (animatorSet == null) {
                this.f46233d.a().e(this);
                return;
            }
            i1.d dVarA = this.f46233d.a();
            if (dVarA.m()) {
                e.f46241a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.b1(2)) {
                dVarA.toString();
            }
        }

        @Override // androidx.fragment.app.i1.b
        public void d(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            i1.d dVarA = this.f46233d.a();
            AnimatorSet animatorSet = this.f46234e;
            if (animatorSet == null) {
                this.f46233d.a().e(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.b1(2)) {
                Objects.toString(dVarA);
            }
        }

        @Override // androidx.fragment.app.i1.b
        public void e(@qd.l androidx.activity.m backEvent, @qd.l ViewGroup container) {
            Intrinsics.p(backEvent, "backEvent");
            Intrinsics.p(container, "container");
            i1.d dVarA = this.f46233d.a();
            AnimatorSet animatorSet = this.f46234e;
            if (animatorSet == null) {
                this.f46233d.a().e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !dVarA.h().mTransitioning) {
                return;
            }
            if (FragmentManager.b1(2)) {
                dVarA.toString();
            }
            long jA = d.f46240a.a(animatorSet);
            long jB = (long) (backEvent.b() * jA);
            if (jB == 0) {
                jB = 1;
            }
            if (jB == jA) {
                jB = jA - 1;
            }
            if (FragmentManager.b1(2)) {
                animatorSet.toString();
                dVarA.toString();
            }
            e.f46241a.b(animatorSet, jB);
        }

        @Override // androidx.fragment.app.i1.b
        public void f(@qd.l ViewGroup container) {
            c cVar;
            Intrinsics.p(container, "container");
            if (this.f46233d.b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.f46233d;
            Intrinsics.o(context, "context");
            v.a aVarC = bVar.c(context);
            this.f46234e = aVarC != null ? aVarC.f46396b : null;
            i1.d dVarA = this.f46233d.a();
            Fragment fragmentH = dVarA.h();
            boolean z10 = dVarA.g() == i1.d.b.GONE;
            View view = fragmentH.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.f46234e;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z10, dVarA, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.f46234e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        @qd.m
        public final AnimatorSet h() {
            return this.f46234e;
        }

        @qd.l
        public final b i() {
            return this.f46233d;
        }

        public final void j(@qd.m AnimatorSet animatorSet) {
            this.f46234e = animatorSet;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/f$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @androidx.annotation.x0(24)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final d f46240a = new d();

        private d() {
        }

        @androidx.annotation.u
        public final long a(@qd.l AnimatorSet animatorSet) {
            Intrinsics.p(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @androidx.annotation.x0(26)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final e f46241a = new e();

        private e() {
        }

        @androidx.annotation.u
        public final void a(@qd.l AnimatorSet animatorSet) {
            Intrinsics.p(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        @androidx.annotation.u
        public final void b(@qd.l AnimatorSet animatorSet, long j10) {
            Intrinsics.p(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$f;", "", "Landroidx/fragment/app/i1$d;", "operation", "<init>", "(Landroidx/fragment/app/i1$d;)V", "a", "Landroidx/fragment/app/i1$d;", "()Landroidx/fragment/app/i1$d;", "", "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class C0401f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final i1.d f46242a;

        public C0401f(@qd.l i1.d operation) {
            Intrinsics.p(operation, "operation");
            this.f46242a = operation;
        }

        @qd.l
        public final i1.d a() {
            return this.f46242a;
        }

        public final boolean b() {
            View view = this.f46242a.h().mView;
            i1.d.b bVarA = view != null ? i1.d.b.Companion.a(view) : null;
            i1.d.b bVarG = this.f46242a.g();
            if (bVarA == bVarG) {
                return true;
            }
            i1.d.b bVar = i1.d.b.VISIBLE;
            return (bVarA == bVar || bVarG == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001d\u0010]\u001a\u00020V8\u0006¢\u0006\u0012\n\u0004\bW\u0010X\u0012\u0004\b[\u0010\\\u001a\u0004\bY\u0010ZR$\u0010b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010?\u001a\u0004\b_\u0010A\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010S\u001a\u0004\bc\u0010U\"\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010UR\u0011\u0010j\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bi\u0010U¨\u0006k"}, d2 = {"Landroidx/fragment/app/f$g;", "Landroidx/fragment/app/i1$b;", "", "Landroidx/fragment/app/f$h;", "transitionInfos", "Landroidx/fragment/app/i1$d;", "firstOut", "lastIn", "Landroidx/fragment/app/a1;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Landroidx/collection/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/i1$d;Landroidx/fragment/app/i1$d;Landroidx/fragment/app/a1;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/a;Landroidx/collection/a;Z)V", "Landroid/view/ViewGroup;", "container", "Lkotlin/Pair;", "o", "(Landroid/view/ViewGroup;Landroidx/fragment/app/i1$d;Landroidx/fragment/app/i1$d;)Lkotlin/Pair;", "enteringViews", "Lkotlin/Function0;", "", "executeTransition", "N", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/m;", "backEvent", "e", "(Landroidx/activity/m;Landroid/view/ViewGroup;)V", "d", "c", "Ljava/util/List;", "F", "()Ljava/util/List;", "Landroidx/fragment/app/i1$d;", "v", "()Landroidx/fragment/app/i1$d;", "x", "g", "Landroidx/fragment/app/a1;", "E", "()Landroidx/fragment/app/a1;", "h", "Ljava/lang/Object;", "D", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "A", "()Ljava/util/ArrayList;", "j", "B", "k", "Landroidx/collection/a;", "C", "()Landroidx/collection/a;", "l", "t", "m", "u", "w", "y", "p", "Z", "J", "()Z", "Landroidx/core/os/f;", "q", "Landroidx/core/os/f;", "G", "()Landroidx/core/os/f;", "H", "()V", "transitionSignal", "r", "s", "O", "(Ljava/lang/Object;)V", "controller", "z", "P", "(Z)V", "noControllerReturned", "b", "isSeekingSupported", "I", "transitioning", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1176:1\n1726#2,3:1177\n1726#2,3:1180\n1855#2,2:1183\n1549#2:1185\n1620#2,3:1186\n1855#2,2:1189\n1855#2,2:1192\n1549#2:1194\n1620#2,3:1195\n1855#2,2:1198\n1#3:1191\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect\n*L\n726#1:1177,3\n735#1:1180,3\n743#1:1183,2\n772#1:1185\n772#1:1186,3\n772#1:1189,2\n857#1:1192,2\n889#1:1194\n889#1:1195,3\n889#1:1198,2\n*E\n"})
    static final class g extends i1.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final List<h> f46243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final i1.d f46244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private final i1.d f46245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final a1 f46246g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private final Object f46247h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final ArrayList<View> f46248i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final ArrayList<View> f46249j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private final androidx.collection.a<String, String> f46250k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final ArrayList<String> f46251l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private final ArrayList<String> f46252m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private final androidx.collection.a<String, View> f46253n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        private final androidx.collection.a<String, View> f46254o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final boolean f46255p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.l
        private final androidx.core.os.f f46256q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.m
        private Object f46257r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f46258s;

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f46260c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f46261d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f46260c = viewGroup;
                this.f46261d = obj;
            }

            public final void d() {
                g.this.E().e(this.f46260c, this.f46261d);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f46263c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f46264d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Function0<Unit>> f46265e;

            /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "h", "()V"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1176:1\n1726#2,3:1177\n1855#2,2:1180\n1855#2,2:1182\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n*L\n806#1:1177,3\n811#1:1180,2\n836#1:1182,2\n*E\n"})
            static final class a extends Lambda implements Function0<Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ g f46266b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Object f46267c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ViewGroup f46268d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f46266b = gVar;
                    this.f46267c = obj;
                    this.f46268d = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void i(g this$0, ViewGroup container) {
                    Intrinsics.p(this$0, "this$0");
                    Intrinsics.p(container, "$container");
                    Iterator<T> it = this$0.F().iterator();
                    while (it.hasNext()) {
                        i1.d dVarA = ((h) it.next()).a();
                        View view = dVarA.h().getView();
                        if (view != null) {
                            dVarA.g().b(view, container);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void j(g this$0) {
                    Intrinsics.p(this$0, "this$0");
                    FragmentManager.b1(2);
                    Iterator<T> it = this$0.F().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).a().e(this$0);
                    }
                }

                public final void h() {
                    List<h> listF = this.f46266b.F();
                    if (!(listF instanceof Collection) || !listF.isEmpty()) {
                        Iterator<T> it = listF.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).a().m()) {
                                FragmentManager.b1(2);
                                androidx.core.os.f fVar = new androidx.core.os.f();
                                a1 a1VarE = this.f46266b.E();
                                Fragment fragmentH = this.f46266b.F().get(0).a().h();
                                Object obj = this.f46267c;
                                final g gVar = this.f46266b;
                                a1VarE.y(fragmentH, obj, fVar, new Runnable() { // from class: androidx.fragment.app.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        f.g.b.a.j(gVar);
                                    }
                                });
                                fVar.a();
                                return;
                            }
                        }
                    }
                    FragmentManager.b1(2);
                    a1 a1VarE2 = this.f46266b.E();
                    Object objS = this.f46266b.s();
                    Intrinsics.m(objS);
                    final g gVar2 = this.f46266b;
                    final ViewGroup viewGroup = this.f46268d;
                    a1VarE2.d(objS, new Runnable() { // from class: androidx.fragment.app.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.b.a.i(gVar2, viewGroup);
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    h();
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.f46263c = viewGroup;
                this.f46264d = obj;
                this.f46265e = objectRef;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.fragment.app.f$g$b$a] */
            public final void d() {
                FragmentManager.b1(2);
                g gVar = g.this;
                gVar.O(gVar.E().j(this.f46263c, this.f46264d));
                if (g.this.s() == null) {
                    FragmentManager.b1(2);
                    g.this.P(true);
                    return;
                }
                this.f46265e.f108336a = new a(g.this, this.f46264d, this.f46263c);
                if (FragmentManager.b1(2)) {
                    Objects.toString(g.this.v());
                    Objects.toString(g.this.x());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        public g(@qd.l List<h> transitionInfos, @qd.m i1.d dVar, @qd.m i1.d dVar2, @qd.l a1 transitionImpl, @qd.m Object obj, @qd.l ArrayList<View> sharedElementFirstOutViews, @qd.l ArrayList<View> sharedElementLastInViews, @qd.l androidx.collection.a<String, String> sharedElementNameMapping, @qd.l ArrayList<String> enteringNames, @qd.l ArrayList<String> exitingNames, @qd.l androidx.collection.a<String, View> firstOutViews, @qd.l androidx.collection.a<String, View> lastInViews, boolean z10) {
            Intrinsics.p(transitionInfos, "transitionInfos");
            Intrinsics.p(transitionImpl, "transitionImpl");
            Intrinsics.p(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.p(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.p(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.p(enteringNames, "enteringNames");
            Intrinsics.p(exitingNames, "exitingNames");
            Intrinsics.p(firstOutViews, "firstOutViews");
            Intrinsics.p(lastInViews, "lastInViews");
            this.f46243d = transitionInfos;
            this.f46244e = dVar;
            this.f46245f = dVar2;
            this.f46246g = transitionImpl;
            this.f46247h = obj;
            this.f46248i = sharedElementFirstOutViews;
            this.f46249j = sharedElementLastInViews;
            this.f46250k = sharedElementNameMapping;
            this.f46251l = enteringNames;
            this.f46252m = exitingNames;
            this.f46253n = firstOutViews;
            this.f46254o = lastInViews;
            this.f46255p = z10;
            this.f46256q = new androidx.core.os.f();
        }

        public static /* synthetic */ void H() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void K(i1.d operation, g this$0) {
            Intrinsics.p(operation, "$operation");
            Intrinsics.p(this$0, "this$0");
            if (FragmentManager.b1(2)) {
                operation.toString();
            }
            operation.e(this$0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void L(Ref.ObjectRef seekCancelLambda) {
            Intrinsics.p(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.f108336a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void M(i1.d operation, g this$0) {
            Intrinsics.p(operation, "$operation");
            Intrinsics.p(this$0, "this$0");
            if (FragmentManager.b1(2)) {
                operation.toString();
            }
            operation.e(this$0);
        }

        private final void N(ArrayList<View> arrayList, ViewGroup viewGroup, Function0<Unit> function0) {
            y0.e(arrayList, 4);
            ArrayList<String> arrayListQ = this.f46246g.q(this.f46249j);
            if (FragmentManager.b1(2)) {
                ArrayList<View> arrayList2 = this.f46248i;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    View sharedElementFirstOutViews = arrayList2.get(i10);
                    i10++;
                    Intrinsics.o(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = sharedElementFirstOutViews;
                    view.toString();
                    y1.C0(view);
                }
                ArrayList<View> arrayList3 = this.f46249j;
                int size2 = arrayList3.size();
                int i11 = 0;
                while (i11 < size2) {
                    View sharedElementLastInViews = arrayList3.get(i11);
                    i11++;
                    Intrinsics.o(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = sharedElementLastInViews;
                    view2.toString();
                    y1.C0(view2);
                }
            }
            function0.invoke();
            this.f46246g.A(viewGroup, this.f46248i, this.f46249j, arrayListQ, this.f46250k);
            y0.e(arrayList, 0);
            this.f46246g.C(this.f46247h, this.f46248i, this.f46249j);
        }

        private final void n(ArrayList<View> arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (f2.g(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    n(arrayList, childAt);
                }
            }
        }

        private final Pair<ArrayList<View>, Object> o(ViewGroup viewGroup, i1.d dVar, final i1.d dVar2) {
            final i1.d dVar3 = dVar;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.f46243d.iterator();
            boolean z10 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().g() && dVar2 != null && dVar3 != null && !this.f46250k.isEmpty() && this.f46247h != null) {
                    y0.a(dVar3.h(), dVar2.h(), this.f46255p, this.f46253n, true);
                    androidx.core.view.g1.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.p(dVar3, dVar2, this);
                        }
                    });
                    this.f46248i.addAll(this.f46253n.values());
                    if (!this.f46252m.isEmpty()) {
                        String str = this.f46252m.get(0);
                        Intrinsics.o(str, "exitingNames[0]");
                        view2 = (View) this.f46253n.get(str);
                        this.f46246g.x(this.f46247h, view2);
                    }
                    this.f46249j.addAll(this.f46254o.values());
                    if (!this.f46251l.isEmpty()) {
                        String str2 = this.f46251l.get(0);
                        Intrinsics.o(str2, "enteringNames[0]");
                        final View view3 = (View) this.f46254o.get(str2);
                        if (view3 != null) {
                            final a1 a1Var = this.f46246g;
                            androidx.core.view.g1.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.h
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f.g.q(a1Var, view3, rect);
                                }
                            });
                            z10 = true;
                        }
                    }
                    this.f46246g.B(this.f46247h, view, this.f46248i);
                    a1 a1Var2 = this.f46246g;
                    Object obj = this.f46247h;
                    a1Var2.u(obj, null, null, null, null, obj, this.f46249j);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it2 = this.f46243d.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                i1.d dVarA = next.a();
                Object objH = this.f46246g.h(next.f());
                if (objH != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    boolean z11 = z10;
                    View view4 = dVarA.h().mView;
                    Iterator<h> it3 = it2;
                    Intrinsics.o(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.f46247h != null && (dVarA == dVar2 || dVarA == dVar3)) {
                        if (dVarA == dVar2) {
                            arrayList2.removeAll(CollectionsKt.f6(this.f46248i));
                        } else {
                            arrayList2.removeAll(CollectionsKt.f6(this.f46249j));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.f46246g.a(objH, view);
                    } else {
                        this.f46246g.b(objH, arrayList2);
                        this.f46246g.u(objH, objH, arrayList2, null, null, null, null);
                        if (dVarA.g() == i1.d.b.GONE) {
                            dVarA.q(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(dVarA.h().mView);
                            this.f46246g.t(objH, dVarA.h().mView, arrayList3);
                            androidx.core.view.g1.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (dVarA.g() == i1.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z11) {
                            this.f46246g.w(objH, rect);
                        }
                        if (FragmentManager.b1(2)) {
                            objH.toString();
                            int size = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size) {
                                View transitioningViews = arrayList2.get(i10);
                                i10++;
                                Intrinsics.o(transitioningViews, "transitioningViews");
                                transitioningViews.toString();
                            }
                        }
                    } else {
                        this.f46246g.x(objH, view2);
                        if (FragmentManager.b1(2)) {
                            objH.toString();
                            int size2 = arrayList2.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                View transitioningViews2 = arrayList2.get(i11);
                                i11++;
                                Intrinsics.o(transitioningViews2, "transitioningViews");
                                transitioningViews2.toString();
                            }
                        }
                    }
                    if (next.h()) {
                        objP = this.f46246g.p(objP, objH, null);
                    } else {
                        objP2 = this.f46246g.p(objP2, objH, null);
                    }
                    dVar3 = dVar;
                    z10 = z11;
                    it2 = it3;
                } else {
                    dVar3 = dVar;
                }
            }
            Object objO = this.f46246g.o(objP, objP2, this.f46247h);
            if (FragmentManager.b1(2)) {
                Objects.toString(objO);
                viewGroup.toString();
            }
            return new Pair<>(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(i1.d dVar, i1.d dVar2, g this$0) {
            Intrinsics.p(this$0, "this$0");
            y0.a(dVar.h(), dVar2.h(), this$0.f46255p, this$0.f46254o, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(a1 impl, View view, Rect lastInEpicenterRect) {
            Intrinsics.p(impl, "$impl");
            Intrinsics.p(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.k(view, lastInEpicenterRect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList transitioningViews) {
            Intrinsics.p(transitioningViews, "$transitioningViews");
            y0.e(transitioningViews, 4);
        }

        @qd.l
        public final ArrayList<View> A() {
            return this.f46248i;
        }

        @qd.l
        public final ArrayList<View> B() {
            return this.f46249j;
        }

        @qd.l
        public final androidx.collection.a<String, String> C() {
            return this.f46250k;
        }

        @qd.m
        public final Object D() {
            return this.f46247h;
        }

        @qd.l
        public final a1 E() {
            return this.f46246g;
        }

        @qd.l
        public final List<h> F() {
            return this.f46243d;
        }

        @qd.l
        public final androidx.core.os.f G() {
            return this.f46256q;
        }

        public final boolean I() {
            List<h> list = this.f46243d;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).a().h().mTransitioning) {
                    return false;
                }
            }
            return true;
        }

        public final boolean J() {
            return this.f46255p;
        }

        public final void O(@qd.m Object obj) {
            this.f46257r = obj;
        }

        public final void P(boolean z10) {
            this.f46258s = z10;
        }

        @Override // androidx.fragment.app.i1.b
        public boolean b() {
            if (!this.f46246g.m()) {
                return false;
            }
            List<h> list = this.f46243d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.f() == null || !this.f46246g.n(hVar.f())) {
                        return false;
                    }
                }
            }
            Object obj = this.f46247h;
            return obj == null || this.f46246g.n(obj);
        }

        @Override // androidx.fragment.app.i1.b
        public void c(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            this.f46256q.a();
        }

        @Override // androidx.fragment.app.i1.b
        public void d(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            int i10 = 0;
            if (!container.isLaidOut() || this.f46258s) {
                for (h hVar : this.f46243d) {
                    i1.d dVarA = hVar.a();
                    if (FragmentManager.b1(2)) {
                        if (this.f46258s) {
                            Objects.toString(dVarA);
                        } else {
                            container.toString();
                            Objects.toString(dVarA);
                        }
                    }
                    hVar.a().e(this);
                }
                this.f46258s = false;
                return;
            }
            Object obj = this.f46257r;
            if (obj != null) {
                this.f46246g.c(obj);
                if (FragmentManager.b1(2)) {
                    Objects.toString(this.f46244e);
                    Objects.toString(this.f46245f);
                    return;
                }
                return;
            }
            Pair<ArrayList<View>, Object> pairO = o(container, this.f46245f, this.f46244e);
            ArrayList<View> arrayListA = pairO.a();
            Object objB = pairO.b();
            List<h> list = this.f46243d;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).a());
            }
            int size = arrayList.size();
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                final i1.d dVar = (i1.d) obj2;
                this.f46246g.y(dVar.h(), objB, this.f46256q, new Runnable() { // from class: androidx.fragment.app.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.g.K(dVar, this);
                    }
                });
            }
            N(arrayListA, container, new a(container, objB));
            if (FragmentManager.b1(2)) {
                Objects.toString(this.f46244e);
                Objects.toString(this.f46245f);
            }
        }

        @Override // androidx.fragment.app.i1.b
        public void e(@qd.l androidx.activity.m backEvent, @qd.l ViewGroup container) {
            Intrinsics.p(backEvent, "backEvent");
            Intrinsics.p(container, "container");
            Object obj = this.f46257r;
            if (obj != null) {
                this.f46246g.v(obj, backEvent.b());
            }
        }

        @Override // androidx.fragment.app.i1.b
        public void f(@qd.l ViewGroup container) {
            Intrinsics.p(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.f46243d.iterator();
                while (it.hasNext()) {
                    i1.d dVarA = ((h) it.next()).a();
                    if (FragmentManager.b1(2)) {
                        container.toString();
                        Objects.toString(dVarA);
                    }
                }
                return;
            }
            if (I() && this.f46247h != null && !b()) {
                Objects.toString(this.f46247h);
                Objects.toString(this.f46244e);
                Objects.toString(this.f46245f);
            }
            if (b() && I()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Pair<ArrayList<View>, Object> pairO = o(container, this.f46245f, this.f46244e);
                ArrayList<View> arrayListA = pairO.a();
                Object objB = pairO.b();
                List<h> list = this.f46243d;
                ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((h) it2.next()).a());
                }
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    final i1.d dVar = (i1.d) arrayList.get(i10);
                    this.f46246g.z(dVar.h(), objB, this.f46256q, new Runnable() { // from class: androidx.fragment.app.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.L(objectRef);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.M(dVar, this);
                        }
                    });
                }
                N(arrayListA, container, new b(container, objB, objectRef));
            }
        }

        @qd.m
        public final Object s() {
            return this.f46257r;
        }

        @qd.l
        public final ArrayList<String> t() {
            return this.f46251l;
        }

        @qd.l
        public final ArrayList<String> u() {
            return this.f46252m;
        }

        @qd.m
        public final i1.d v() {
            return this.f46244e;
        }

        @qd.l
        public final androidx.collection.a<String, View> w() {
            return this.f46253n;
        }

        @qd.m
        public final i1.d x() {
            return this.f46245f;
        }

        @qd.l
        public final androidx.collection.a<String, View> y() {
            return this.f46254o;
        }

        public final boolean z() {
            return this.f46258s;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/f$h;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/i1$d;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/i1$d;ZZ)V", "", "transition", "Landroidx/fragment/app/a1;", "d", "(Ljava/lang/Object;)Landroidx/fragment/app/a1;", "g", "()Z", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Landroidx/fragment/app/a1;", "handlingImpl", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class h extends C0401f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Object f46269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f46270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final Object f46271d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@qd.l i1.d operation, boolean z10, boolean z11) {
            Object returnTransition;
            super(operation);
            Intrinsics.p(operation, "operation");
            i1.d.b bVarG = operation.g();
            i1.d.b bVar = i1.d.b.VISIBLE;
            if (bVarG == bVar) {
                Fragment fragmentH = operation.h();
                returnTransition = z10 ? fragmentH.getReenterTransition() : fragmentH.getEnterTransition();
            } else {
                Fragment fragmentH2 = operation.h();
                returnTransition = z10 ? fragmentH2.getReturnTransition() : fragmentH2.getExitTransition();
            }
            this.f46269b = returnTransition;
            this.f46270c = operation.g() == bVar ? z10 ? operation.h().getAllowReturnTransitionOverlap() : operation.h().getAllowEnterTransitionOverlap() : true;
            this.f46271d = z11 ? z10 ? operation.h().getSharedElementReturnTransition() : operation.h().getSharedElementEnterTransition() : null;
        }

        private final a1 d(Object obj) {
            if (obj == null) {
                return null;
            }
            a1 a1Var = y0.f46439b;
            if (a1Var != null && a1Var.g(obj)) {
                return a1Var;
            }
            a1 a1Var2 = y0.f46440c;
            if (a1Var2 != null && a1Var2.g(obj)) {
                return a1Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + a().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        @qd.m
        public final a1 c() {
            a1 a1VarD = d(this.f46269b);
            a1 a1VarD2 = d(this.f46271d);
            if (a1VarD == null || a1VarD2 == null || a1VarD == a1VarD2) {
                return a1VarD == null ? a1VarD2 : a1VarD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + a().h() + " returned Transition " + this.f46269b + " which uses a different Transition  type than its shared element transition " + this.f46271d).toString());
        }

        @qd.m
        public final Object e() {
            return this.f46271d;
        }

        @qd.m
        public final Object f() {
            return this.f46269b;
        }

        public final boolean g() {
            return this.f46271d != null;
        }

        public final boolean h() {
            return this.f46270c;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", "d", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class i extends Lambda implements Function1<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Collection<String> f46272b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection<String> collection) {
            super(1);
            this.f46272b = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@qd.l Map.Entry<String, View> entry) {
            Intrinsics.p(entry, "entry");
            return Boolean.valueOf(CollectionsKt.a2(this.f46272b, y1.C0(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@qd.l ViewGroup container) {
        super(container);
        Intrinsics.p(container, "container");
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    private final void F(List<b> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList2, ((b) it.next()).a().f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        int i10 = 0;
        boolean z10 = false;
        for (b bVar : list) {
            Context context = t().getContext();
            i1.d dVarA = bVar.a();
            Intrinsics.o(context, "context");
            v.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f46396b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragmentH = dVarA.h();
                    if (dVarA.f().isEmpty()) {
                        if (dVarA.g() == i1.d.b.GONE) {
                            dVarA.q(false);
                        }
                        dVarA.b(new c(bVar));
                        z10 = true;
                    } else if (FragmentManager.b1(2)) {
                        Objects.toString(fragmentH);
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar2 = (b) obj;
            i1.d dVarA2 = bVar2.a();
            Fragment fragmentH2 = dVarA2.h();
            if (zIsEmpty) {
                if (!z10) {
                    dVarA2.b(new a(bVar2));
                } else if (FragmentManager.b1(2)) {
                    Objects.toString(fragmentH2);
                }
            } else if (FragmentManager.b1(2)) {
                Objects.toString(fragmentH2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(f this$0, i1.d operation) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(operation, "$operation");
        this$0.c(operation);
    }

    private final void H(List<h> list, boolean z10, i1.d dVar, i1.d dVar2) {
        Object objD;
        int i10;
        String str;
        androidx.core.app.p0 p0Var;
        String str2;
        int i11;
        String str3;
        String strB;
        String str4;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((h) obj).b()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            i12++;
            if (((h) obj2).c() != null) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        int i13 = 0;
        a1 a1Var = null;
        while (i13 < size2) {
            Object obj3 = arrayList2.get(i13);
            i13++;
            h hVar = (h) obj3;
            a1 a1VarC = hVar.c();
            if (a1Var != null && a1VarC != a1Var) {
                StringBuilder sb2 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb2.append(hVar.a().h());
                sb2.append(" returned Transition ");
                throw new IllegalArgumentException(androidx.camera.core.impl.d.a(sb2, hVar.f(), " which uses a different Transition type than other Fragments.").toString());
            }
            a1Var = a1VarC;
        }
        if (a1Var == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        androidx.collection.a aVar = new androidx.collection.a();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        androidx.collection.a<String, View> aVar2 = new androidx.collection.a<>();
        androidx.collection.a<String, View> aVar3 = new androidx.collection.a<>();
        int size3 = arrayList2.size();
        ArrayList sharedElementTargetNames = arrayList5;
        ArrayList sharedElementSourceNames = arrayList6;
        int i14 = 0;
        loop3: while (true) {
            objD = null;
            while (i14 < size3) {
                Object obj4 = arrayList2.get(i14);
                int i15 = i14 + 1;
                h hVar2 = (h) obj4;
                if (hVar2.g() && dVar != null && dVar2 != null) {
                    objD = a1Var.D(a1Var.h(hVar2.e()));
                    sharedElementSourceNames = dVar2.h().getSharedElementSourceNames();
                    Intrinsics.o(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList sharedElementSourceNames2 = dVar.h().getSharedElementSourceNames();
                    Intrinsics.o(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList sharedElementTargetNames2 = dVar.h().getSharedElementTargetNames();
                    Intrinsics.o(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                    int size4 = sharedElementTargetNames2.size();
                    i10 = i15;
                    int i16 = 0;
                    while (i16 < size4) {
                        int i17 = size4;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i16));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i16));
                        }
                        i16++;
                        size4 = i17;
                    }
                    sharedElementTargetNames = dVar2.h().getSharedElementTargetNames();
                    Intrinsics.o(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? new Pair(dVar.h().getExitTransitionCallback(), dVar2.h().getEnterTransitionCallback()) : new Pair(dVar.h().getEnterTransitionCallback(), dVar2.h().getExitTransitionCallback());
                    androidx.core.app.p0 p0Var2 = (androidx.core.app.p0) pair.a();
                    androidx.core.app.p0 p0Var3 = (androidx.core.app.p0) pair.b();
                    int size5 = sharedElementSourceNames.size();
                    int i18 = 0;
                    while (true) {
                        str = "enteringNames[i]";
                        p0Var = p0Var3;
                        str2 = "exitingNames[i]";
                        if (i18 >= size5) {
                            break;
                        }
                        int i19 = size5;
                        Object obj5 = sharedElementSourceNames.get(i18);
                        Intrinsics.o(obj5, "exitingNames[i]");
                        Object obj6 = sharedElementTargetNames.get(i18);
                        Intrinsics.o(obj6, "enteringNames[i]");
                        aVar.put((String) obj5, (String) obj6);
                        i18++;
                        p0Var3 = p0Var;
                        size5 = i19;
                    }
                    if (FragmentManager.b1(2)) {
                        int size6 = sharedElementTargetNames.size();
                        i11 = 2;
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj7 = sharedElementTargetNames.get(i20);
                            i20++;
                        }
                        int size7 = sharedElementSourceNames.size();
                        int i21 = 0;
                        while (i21 < size7) {
                            Object obj8 = sharedElementSourceNames.get(i21);
                            i21++;
                        }
                    } else {
                        i11 = 2;
                    }
                    View view = dVar.h().mView;
                    Intrinsics.o(view, "firstOut.fragment.mView");
                    I(aVar2, view);
                    aVar2.p(sharedElementSourceNames);
                    if (p0Var2 != null) {
                        if (FragmentManager.b1(i11)) {
                            dVar.toString();
                        }
                        int size8 = sharedElementSourceNames.size() - 1;
                        if (size8 >= 0) {
                            while (true) {
                                int i22 = size8 - 1;
                                Object obj9 = sharedElementSourceNames.get(size8);
                                Intrinsics.o(obj9, str2);
                                String str5 = (String) obj9;
                                View view2 = (View) aVar2.get(str5);
                                if (view2 == null) {
                                    aVar.remove(str5);
                                    str4 = str2;
                                } else {
                                    str4 = str2;
                                    if (!str5.equals(y1.C0(view2))) {
                                        aVar.put(y1.C0(view2), (String) aVar.remove(str5));
                                    }
                                }
                                if (i22 < 0) {
                                    break;
                                }
                                size8 = i22;
                                str2 = str4;
                            }
                        }
                    } else {
                        aVar.p(aVar2.keySet());
                    }
                    View view3 = dVar2.h().mView;
                    Intrinsics.o(view3, "lastIn.fragment.mView");
                    I(aVar3, view3);
                    aVar3.p(sharedElementTargetNames);
                    aVar3.p(aVar.values());
                    if (p0Var != null) {
                        if (FragmentManager.b1(i11)) {
                            dVar2.toString();
                        }
                        int size9 = sharedElementTargetNames.size() - 1;
                        if (size9 >= 0) {
                            while (true) {
                                int i23 = size9 - 1;
                                Object obj10 = sharedElementTargetNames.get(size9);
                                Intrinsics.o(obj10, str);
                                String str6 = (String) obj10;
                                View view4 = (View) aVar3.get(str6);
                                if (view4 == null) {
                                    String strB2 = y0.b(aVar, str6);
                                    if (strB2 != null) {
                                        aVar.remove(strB2);
                                    }
                                    str3 = str;
                                } else {
                                    str3 = str;
                                    if (!str6.equals(y1.C0(view4)) && (strB = y0.b(aVar, str6)) != null) {
                                        aVar.put(strB, y1.C0(view4));
                                    }
                                }
                                if (i23 < 0) {
                                    break;
                                }
                                size9 = i23;
                                str = str3;
                            }
                        }
                    } else {
                        y0.d(aVar, aVar3);
                    }
                    J(aVar2, aVar.keySet());
                    J(aVar3, aVar.values());
                    if (aVar.isEmpty()) {
                        break;
                    }
                } else {
                    i10 = i15;
                }
                i14 = i10;
            }
            Objects.toString(objD);
            dVar.toString();
            dVar2.toString();
            arrayList3.clear();
            arrayList4.clear();
            i14 = i10;
        }
        if (objD == null) {
            if (arrayList2.isEmpty()) {
                return;
            }
            int size10 = arrayList2.size();
            int i24 = 0;
            while (i24 < size10) {
                Object obj11 = arrayList2.get(i24);
                i24++;
                if (((h) obj11).f() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList2, dVar, dVar2, a1Var, objD, arrayList3, arrayList4, aVar, sharedElementTargetNames, sharedElementSourceNames, aVar2, aVar3, z10);
        int size11 = arrayList2.size();
        int i25 = 0;
        while (i25 < size11) {
            Object obj12 = arrayList2.get(i25);
            i25++;
            ((h) obj12).a().b(gVar);
        }
    }

    private final void I(Map<String, View> map, View view) {
        String strC0 = y1.C0(view);
        if (strC0 != null) {
            map.put(strC0, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    I(map, childAt);
                }
            }
        }
    }

    private final void J(androidx.collection.a<String, View> aVar, Collection<String> collection) {
        CollectionsKt.S0(aVar.entrySet(), new i(collection));
    }

    private final void K(List<? extends i1.d> list) {
        Fragment fragmentH = ((i1.d) CollectionsKt.u3(list)).h();
        for (i1.d dVar : list) {
            dVar.h().mAnimationInfo.f46035c = fragmentH.mAnimationInfo.f46035c;
            dVar.h().mAnimationInfo.f46036d = fragmentH.mAnimationInfo.f46036d;
            dVar.h().mAnimationInfo.f46037e = fragmentH.mAnimationInfo.f46037e;
            dVar.h().mAnimationInfo.f46038f = fragmentH.mAnimationInfo.f46038f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    @Override // androidx.fragment.app.i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(@qd.l List<? extends i1.d> operations, boolean z10) {
        i1.d dVar;
        Object next;
        Intrinsics.p(operations, "operations");
        FragmentManager.b1(2);
        Iterator<T> it = operations.iterator();
        while (true) {
            dVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            i1.d dVar2 = (i1.d) next;
            i1.d.b.a aVar = i1.d.b.Companion;
            View view = dVar2.h().mView;
            Intrinsics.o(view, "operation.fragment.mView");
            i1.d.b bVarA = aVar.a(view);
            i1.d.b bVar = i1.d.b.VISIBLE;
            if (bVarA == bVar && dVar2.g() != bVar) {
                break;
            }
        }
        i1.d dVar3 = (i1.d) next;
        ListIterator<? extends i1.d> listIterator = operations.listIterator(operations.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            i1.d dVarPrevious = listIterator.previous();
            i1.d dVar4 = dVarPrevious;
            i1.d.b.a aVar2 = i1.d.b.Companion;
            View view2 = dVar4.h().mView;
            Intrinsics.o(view2, "operation.fragment.mView");
            i1.d.b bVarA2 = aVar2.a(view2);
            i1.d.b bVar2 = i1.d.b.VISIBLE;
            if (bVarA2 != bVar2 && dVar4.g() == bVar2) {
                dVar = dVarPrevious;
                break;
            }
        }
        i1.d dVar5 = dVar;
        if (FragmentManager.b1(2)) {
            Objects.toString(dVar3);
            Objects.toString(dVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        K(operations);
        for (final i1.d dVar6 : operations) {
            arrayList.add(new b(dVar6, z10));
            boolean z11 = false;
            if (z10) {
                if (dVar6 == dVar3) {
                    z11 = true;
                }
            } else if (dVar6 == dVar5) {
            }
            arrayList2.add(new h(dVar6, z10, z11));
            dVar6.a(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.G(this.f46197a, dVar6);
                }
            });
        }
        H(arrayList2, z10, dVar3, dVar5);
        F(arrayList);
    }
}