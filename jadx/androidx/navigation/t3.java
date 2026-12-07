package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.navigation.a2;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00020-B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u000b2\n\u0010$\u001a\u00060\u001dj\u0002`\u001eH\u0016¢\u0006\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00106\u001a\u00020#2\u0006\u00103\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010\n\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "D", "", "<init>", "()V", "", "name", "(Ljava/lang/String;)V", "Landroidx/navigation/y3;", "state", "", "j", "(Landroidx/navigation/y3;)V", "c", "()Landroidx/navigation/a2;", "", "Landroidx/navigation/p0;", "entries", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "backStackEntry", "k", "(Landroidx/navigation/p0;)V", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "g", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;", "popUpTo", "", "savedState", "o", "(Landroidx/navigation/p0;Z)V", "p", "()Z", "n", "()Landroid/os/Bundle;", "m", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "_name", "b", "Landroidx/navigation/y3;", "_state", "value", "Z", "f", "isAttached", "d", "()Ljava/lang/String;", "e", "()Landroidx/navigation/y3;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,260:1\n1317#2,2:261\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n*L\n154#1:261,2\n*E\n"})
public abstract class t3<D extends a2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final String f59365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private y3 f59366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59367c;

    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/navigation/t3$a;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/t3$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    public @interface b {
        String value();
    }

    public t3() {
        this.f59365a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 i(t3 t3Var, y2 y2Var, a aVar, p0 backStackEntry) {
        a2 a2VarG;
        Intrinsics.p(backStackEntry, "backStackEntry");
        a2 a2VarF = backStackEntry.f();
        if (a2VarF == null) {
            a2VarF = null;
        }
        if (a2VarF == null || (a2VarG = t3Var.g(a2VarF, backStackEntry.b(), y2Var, aVar)) == null) {
            return null;
        }
        return a2VarG.equals(a2VarF) ? backStackEntry : t3Var.e().b(a2VarG, a2VarG.j(backStackEntry.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(c3 navOptions) {
        Intrinsics.p(navOptions, "$this$navOptions");
        navOptions.z(true);
        return Unit.f107790a;
    }

    @qd.l
    public abstract D c();

    @qd.l
    public final String d() {
        String str = this.f59365a;
        if (str != null) {
            return str;
        }
        String strV = ((ClassReference) Reflection.d(getClass())).V();
        Intrinsics.m(strV);
        return StringsKt.D4(strV, "Navigator");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @qd.l
    public final y3 e() {
        y3 y3Var = this.f59366b;
        if (y3Var != null) {
            return y3Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public final boolean f() {
        return this.f59367c;
    }

    @qd.m
    public a2 g(@qd.l D destination, @qd.m Bundle bundle, @qd.m y2 y2Var, @qd.m a aVar) {
        Intrinsics.p(destination, "destination");
        return destination;
    }

    public void h(@qd.l List<p0> entries, @qd.m final y2 y2Var, @qd.m final a aVar) {
        Intrinsics.p(entries, "entries");
        Iterator it = ((FilteringSequence) SequencesKt.X0(SequencesKt.N1(CollectionsKt.E1(entries), new Function1() { // from class: androidx.navigation.s3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t3.i(this.f59307a, y2Var, aVar, (p0) obj);
            }
        }))).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            }
            e().l((p0) anonymousClass1.next());
        }
    }

    @androidx.annotation.i
    public void j(@qd.l y3 state) {
        Intrinsics.p(state, "state");
        this.f59366b = state;
        this.f59367c = true;
    }

    public void k(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        a2 a2VarF = backStackEntry.f();
        if (a2VarF == null) {
            a2VarF = null;
        }
        if (a2VarF == null) {
            return;
        }
        g(a2VarF, null, d3.a(new r3()), null);
        e().g(backStackEntry);
    }

    public void m(@qd.l Bundle savedState) {
        Intrinsics.p(savedState, "savedState");
    }

    @qd.m
    public Bundle n() {
        return null;
    }

    public void o(@qd.l p0 popUpTo, boolean z10) {
        Intrinsics.p(popUpTo, "popUpTo");
        List<p0> value = e().c().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<p0> listIterator = value.listIterator(value.size());
        p0 p0VarPrevious = null;
        while (p()) {
            p0VarPrevious = listIterator.previous();
            if (Intrinsics.g(p0VarPrevious, popUpTo)) {
                break;
            }
        }
        if (p0VarPrevious != null) {
            e().i(p0VarPrevious, z10);
        }
    }

    public boolean p() {
        return true;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public t3(@qd.l String name) {
        Intrinsics.p(name, "name");
        this.f59365a = name;
    }
}