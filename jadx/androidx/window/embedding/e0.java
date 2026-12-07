package androidx.window.embedding;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EmbeddingAnimationBackground.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/e0;", "", "<init>", "()V", "a", "c", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f64389a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final e0 f64390b = new c(null);

    /* JADX INFO: compiled from: EmbeddingAnimationBackground.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/window/embedding/e0$a;", "Landroidx/window/embedding/e0;", "", "color", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "c", "I", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEmbeddingAnimationBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAnimationBackground.kt\nandroidx/window/embedding/EmbeddingAnimationBackground$ColorBackground\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
    public static final class a extends e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f64391c;

        public a(@androidx.annotation.l @androidx.annotation.g0(from = -16777216, to = -1) int i10) {
            super(null);
            this.f64391c = i10;
            if (Color.alpha(i10) != 255) {
                throw new IllegalArgumentException("Background color must be opaque");
            }
        }

        public final int b() {
            return this.f64391c;
        }

        public boolean equals(@qd.m Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof a) && this.f64391c == ((a) obj).f64391c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f64391c);
        }

        @qd.l
        public String toString() {
            return "ColorBackground{color:" + Integer.toHexString(this.f64391c) + '}';
        }
    }

    /* JADX INFO: compiled from: EmbeddingAnimationBackground.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/window/embedding/e0$b;", "", "<init>", "()V", "", "color", "Landroidx/window/embedding/e0$a;", "b", "(I)Landroidx/window/embedding/e0$a;", "Landroidx/window/embedding/e0;", "a", "(I)Landroidx/window/embedding/e0;", "DEFAULT", "Landroidx/window/embedding/e0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final e0 a(@androidx.annotation.l int i10) {
            return Color.alpha(i10) != 255 ? e0.f64390b : new a(i10);
        }

        @JvmStatic
        @qd.l
        public final a b(@androidx.annotation.l @androidx.annotation.g0(from = -16777216, to = -1) int i10) {
            return new a(i10);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: EmbeddingAnimationBackground.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/window/embedding/e0$c;", "Landroidx/window/embedding/e0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c extends e0 {
        public c() {
            super(null);
        }

        public int hashCode() {
            return -1375720913;
        }

        @qd.l
        public String toString() {
            return "DefaultBackground";
        }
    }

    public /* synthetic */ e0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @qd.l
    public static final a a(@androidx.annotation.l @androidx.annotation.g0(from = -16777216, to = -1) int i10) {
        f64389a.getClass();
        return new a(i10);
    }

    private e0() {
    }
}