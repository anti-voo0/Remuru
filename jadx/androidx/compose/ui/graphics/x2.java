package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/x2;", "Landroidx/compose/ui/graphics/f5;", "dstBrush", "srcBrush", "Landroidx/compose/ui/graphics/n1;", "blendMode", "<init>", "(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "i", "Landroidx/compose/ui/graphics/f5;", "()Landroidx/compose/ui/graphics/f5;", "j", "k", "I", "h", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x2 extends f5 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f33462l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final f5 f33463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final f5 f33464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f33465k;

    public /* synthetic */ x2(f5 f5Var, f5 f5Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f5Var, f5Var2, i10);
    }

    @Override // androidx.compose.ui.graphics.f5
    @qd.l
    public Shader d(long j10) {
        return h1.a(this.f33463i.d(j10), this.f33464j.d(j10), this.f33465k);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) obj;
        return Intrinsics.g(this.f33463i, x2Var.f33463i) && Intrinsics.g(this.f33464j, x2Var.f33464j) && this.f33465k == x2Var.f33465k;
    }

    public final int h() {
        return this.f33465k;
    }

    public int hashCode() {
        return Integer.hashCode(this.f33465k) + ((this.f33464j.hashCode() + (this.f33463i.hashCode() * 31)) * 31);
    }

    @qd.l
    public final f5 i() {
        return this.f33463i;
    }

    @qd.l
    public final f5 j() {
        return this.f33464j;
    }

    @qd.l
    public String toString() {
        return "CompositeShaderBrush(dstBrush=" + this.f33463i + ", srcBrush=" + this.f33464j + ", blendMode=" + ((Object) n1.I(this.f33465k)) + ')';
    }

    private x2(f5 f5Var, f5 f5Var2, int i10) {
        this.f33463i = f5Var;
        this.f33464j = f5Var2;
        this.f33465k = i10;
    }
}