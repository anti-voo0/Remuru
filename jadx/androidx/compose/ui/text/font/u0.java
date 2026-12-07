package androidx.compose.ui.text.font;

import androidx.compose.runtime.z2;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: FontVariation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005\u000f\t\u001e\u000b\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J1\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001b\"\u00020\b¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/font/u0;", "", "<init>", "()V", "", "name", "", "value", "Landroidx/compose/ui/text/font/u0$a;", "a", "(Ljava/lang/String;F)Landroidx/compose/ui/text/font/u0$a;", "d", "(F)Landroidx/compose/ui/text/font/u0$a;", "Landroidx/compose/ui/unit/a0;", "textSize", "e", "(J)Landroidx/compose/ui/text/font/u0$a;", "f", "h", "", "g", "(I)Landroidx/compose/ui/text/font/u0$a;", "c", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "", "settings", "Landroidx/compose/ui/text/font/u0$e;", "b", "(Landroidx/compose/ui/text/font/v0;I[Landroidx/compose/ui/text/font/u0$a;)Landroidx/compose/ui/text/font/u0$e;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,352:1\n118#2,4:353\n118#2,4:357\n118#2,4:361\n118#2,4:365\n118#2,4:369\n118#2,4:373\n118#2,4:377\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation\n*L\n213#1:353,4\n235#1:357,4\n257#1:361,4\n272#1:365,4\n288#1:369,4\n313#1:373,4\n335#1:377,4\n*E\n"})
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u0 f36539a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36540b = 0;

    /* JADX INFO: compiled from: FontVariation.kt */
    @z2
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0003\u000f\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/u0$a;", "", "Landroidx/compose/ui/unit/e;", "density", "", "c", "(Landroidx/compose/ui/unit/e;)F", "", "b", "()Z", "needsDensity", "", "a", "()Ljava/lang/String;", "axisName", "Landroidx/compose/ui/text/font/u0$b;", "Landroidx/compose/ui/text/font/u0$c;", "Landroidx/compose/ui/text/font/u0$d;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.l
        String a();

        boolean b();

        float c(@qd.m androidx.compose.ui.unit.e eVar);
    }

    /* JADX INFO: compiled from: FontVariation.kt */
    @z2
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/font/u0$b;", "Landroidx/compose/ui/text/font/u0$a;", "", "axisName", "", "value", "<init>", "(Ljava/lang/String;F)V", "Landroidx/compose/ui/unit/e;", "density", "c", "(Landroidx/compose/ui/unit/e;)F", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "F", "d", "()F", "Z", "()Z", "needsDensity", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f36541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f36542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f36543c;

        public b(@qd.l String str, float f10) {
            this.f36541a = str;
            this.f36542b = f10;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        @qd.l
        public String a() {
            return this.f36541a;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public boolean b() {
            return this.f36543c;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public float c(@qd.m androidx.compose.ui.unit.e eVar) {
            return this.f36542b;
        }

        public final float d() {
            return this.f36542b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f36541a, bVar.f36541a) && this.f36542b == bVar.f36542b;
        }

        public int hashCode() {
            return Float.hashCode(this.f36542b) + (this.f36541a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("FontVariation.Setting(axisName='");
            sb2.append(this.f36541a);
            sb2.append("', value=");
            return androidx.compose.animation.e.a(sb2, this.f36542b, ')');
        }
    }

    /* JADX INFO: compiled from: FontVariation.kt */
    @z2
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/text/font/u0$c;", "Landroidx/compose/ui/text/font/u0$a;", "", "axisName", "", "value", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/unit/e;", "density", "", "c", "(Landroidx/compose/ui/unit/e;)F", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "I", "d", "Z", "()Z", "needsDensity", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f36544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f36545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f36546c;

        public c(@qd.l String str, int i10) {
            this.f36544a = str;
            this.f36545b = i10;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        @qd.l
        public String a() {
            return this.f36544a;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public boolean b() {
            return this.f36546c;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public float c(@qd.m androidx.compose.ui.unit.e eVar) {
            return this.f36545b;
        }

        public final int d() {
            return this.f36545b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f36544a, cVar.f36544a) && this.f36545b == cVar.f36545b;
        }

        public int hashCode() {
            return (this.f36544a.hashCode() * 31) + this.f36545b;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("FontVariation.Setting(axisName='");
            sb2.append(this.f36544a);
            sb2.append("', value=");
            return androidx.collection.j0.a(sb2, this.f36545b, ')');
        }
    }

    /* JADX INFO: compiled from: FontVariation.kt */
    @z2
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/font/u0$d;", "Landroidx/compose/ui/text/font/u0$a;", "", "axisName", "Landroidx/compose/ui/unit/a0;", "value", "<init>", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "density", "", "c", "(Landroidx/compose/ui/unit/e;)F", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "J", "d", "()J", "Z", "()Z", "needsDensity", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$SettingTextUnit\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,352:1\n136#2,5:353\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$SettingTextUnit\n*L\n137#1:353,5\n*E\n"})
    private static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f36547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f36549c;

        public /* synthetic */ d(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10);
        }

        @Override // androidx.compose.ui.text.font.u0.a
        @qd.l
        public String a() {
            return this.f36547a;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public boolean b() {
            return this.f36549c;
        }

        @Override // androidx.compose.ui.text.font.u0.a
        public float c(@qd.m androidx.compose.ui.unit.e eVar) {
            if (eVar != null) {
                return eVar.s0() * androidx.compose.ui.unit.a0.n(this.f36548b);
            }
            z0.a.f("density must not be null");
            throw new KotlinNothingValueException();
        }

        public final long d() {
            return this.f36548b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.g(this.f36547a, dVar.f36547a) && androidx.compose.ui.unit.a0.j(this.f36548b, dVar.f36548b);
        }

        public int hashCode() {
            return androidx.compose.ui.unit.a0.o(this.f36548b) + (this.f36547a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "FontVariation.Setting(axisName='" + this.f36547a + "', value=" + ((Object) androidx.compose.ui.unit.a0.u(this.f36548b)) + ')';
        }

        private d(String str, long j10) {
            this.f36547a = str;
            this.f36548b = j10;
            this.f36549c = true;
        }
    }

    /* JADX INFO: compiled from: FontVariation.kt */
    @z2
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/font/u0$e;", "", "", "Landroidx/compose/ui/text/font/u0$a;", "settings", "<init>", "([Landroidx/compose/ui/text/font/u0$a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Z", "()Z", "needsDensity", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,352:1\n12797#2,3:353\n3829#2:358\n4344#2,2:359\n118#3,2:356\n121#3:361\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n*L\n58#1:353,3\n60#1:358\n60#1:359,2\n59#1:356,2\n59#1:361\n*E\n"})
    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f36550c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<a> f36551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f36552b;

        public e(@qd.l a... aVarArr) {
            boolean z10 = false;
            for (a aVar : aVarArr) {
                String strA = aVar.a();
                int i10 = 0;
                for (a aVar2 : aVarArr) {
                    if (Intrinsics.g(aVar2.a(), strA)) {
                        i10++;
                    }
                }
                if (i10 != 1) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("'", strA, "' must be unique. Actual [");
                    ArrayList arrayList = new ArrayList();
                    for (a aVar3 : aVarArr) {
                        if (Intrinsics.g(aVar3.a(), strA)) {
                            arrayList.add(aVar3);
                        }
                    }
                    sbA.append(arrayList);
                    sbA.append(']');
                    z0.a.e(sbA.toString());
                }
                z10 = z10 || aVar.b();
            }
            this.f36551a = ArraysKt.cz(aVarArr);
            this.f36552b = z10;
        }

        public final boolean a() {
            return this.f36552b;
        }

        @qd.l
        public final List<a> b() {
            return this.f36551a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.g(this.f36551a, ((e) obj).f36551a);
        }

        public int hashCode() {
            return this.f36551a.hashCode();
        }
    }

    private u0() {
    }

    @qd.l
    public final a a(@qd.l String str, float f10) {
        if (!(str.length() == 4)) {
            z0.a.e("Name must be exactly four characters. Actual: '" + str + '\'');
        }
        return new b(str, f10);
    }

    @qd.l
    public final e b(@qd.l v0 v0Var, int i10, @qd.l a... aVarArr) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.a(g(v0Var.u()));
        spreadBuilder.a(d(i10));
        spreadBuilder.b(aVarArr);
        return new e((a[]) spreadBuilder.d(new a[spreadBuilder.c()]));
    }

    @qd.l
    public final a c(int i10) {
        boolean z10 = false;
        if (-1000 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (!z10) {
            z0.a.e("'GRAD' must be in -1000..1000");
        }
        return new c("GRAD", i10);
    }

    @qd.l
    public final a d(float f10) {
        boolean z10 = false;
        if (0.0f <= f10 && f10 <= 1.0f) {
            z10 = true;
        }
        if (!z10) {
            z0.a.e("'ital' must be in 0.0f..1.0f. Actual: " + f10);
        }
        return new b("ital", f10);
    }

    @qd.l
    public final a e(long j10) {
        if (!androidx.compose.ui.unit.a0.q(j10)) {
            z0.a.e("'opsz' must be provided in sp units");
        }
        return new d("opsz", j10, null);
    }

    @qd.l
    public final a f(float f10) {
        boolean z10 = false;
        if (-90.0f <= f10 && f10 <= 90.0f) {
            z10 = true;
        }
        if (!z10) {
            z0.a.e("'slnt' must be in -90f..90f. Actual: " + f10);
        }
        return new b("slnt", f10);
    }

    @qd.l
    public final a g(int i10) {
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (!z10) {
            z0.a.e("'wght' value must be in [1, 1000]. Actual: " + i10);
        }
        return new c("wght", i10);
    }

    @qd.l
    public final a h(float f10) {
        if (!(f10 > 0.0f)) {
            z0.a.e("'wdth' must be strictly > 0.0f. Actual: " + f10);
        }
        return new b("wdth", f10);
    }
}