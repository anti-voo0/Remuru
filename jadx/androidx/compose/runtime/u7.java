package androidx.compose.runtime;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0005\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003J5\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u00122\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001dH&¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020!2\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020%H&¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H'¢\u0006\u0004\b0\u0010\u0003J\u0017\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000101H'¢\u0006\u0004\b2\u00103R\u0014\u00104\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Landroidx/compose/runtime/u7;", "", "<init>", "()V", "Le0/e;", "rememberManager", "", "s", "(Le0/e;)V", "t", "w", "x", "B", "Landroidx/compose/runtime/h;", "applier", "Landroidx/collection/z2;", "Landroidx/compose/runtime/v4;", "references", "Landroidx/collection/h3;", "Landroidx/compose/runtime/u4;", "F", "(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;", "state", "E", "(Le0/e;Landroidx/compose/runtime/u4;)V", "M", "", "target", "", "Landroidx/compose/runtime/m6;", "O", "(I)Ljava/util/List;", "scope", "", "Q", "(Landroidx/compose/runtime/m6;)Z", "group", "Landroidx/compose/runtime/g;", "anchor", "I", "(ILandroidx/compose/runtime/g;)Z", "parent", "child", "J", "(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z", "", "S", "()Ljava/lang/String;", "U", "", "G", "()Ljava/lang/Iterable;", "isEmpty", "()Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f31473a = 0;

    public abstract void B();

    public abstract void E(@qd.l e0.e eVar, @qd.l u4 u4Var);

    @qd.l
    public abstract androidx.collection.h3<v4, u4> F(@qd.l h<?> hVar, @qd.l androidx.collection.z2<v4> z2Var);

    @qd.l
    @qd.p
    public abstract Iterable<Object> G();

    public abstract boolean I(int i10, @qd.l g gVar);

    public abstract boolean J(@qd.l g gVar, @qd.l g gVar2);

    public abstract void M();

    @qd.m
    public abstract List<m6> O(int i10);

    public abstract boolean Q(@qd.l m6 m6Var);

    @qd.l
    public abstract String S();

    @qd.p
    public abstract void U();

    public abstract boolean isEmpty();

    public abstract void s(@qd.l e0.e eVar);

    public abstract void t();

    public abstract void w();

    public abstract void x(@qd.l e0.e eVar);
}