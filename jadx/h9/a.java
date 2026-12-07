package h9;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.configs.log.e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.log4j.Logger;
import qd.l;

/* JADX INFO: compiled from: ConfigPref.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0017\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lh9/a;", "", "<init>", "()V", "a", "b", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f98364b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final String f98366d = "config_model";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final C1058a f98363a = new C1058a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final Logger f98365c = e.c.f("ConfigPref");

    /* JADX INFO: renamed from: h9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConfigPref.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lh9/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)I", "model", "", "d", "(Landroid/content/Context;I)V", "Lh9/a$b;", "b", "(Landroid/content/Context;)Lh9/a$b;", "", "c", "(Landroid/content/Context;)Z", "Lorg/apache/log4j/Logger;", "logger", "Lorg/apache/log4j/Logger;", "", "PREF_CONFIG_MODEL", "Ljava/lang/String;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C1058a {
        private C1058a() {
        }

        public final int a(@l Context context) {
            Intrinsics.p(context, "context");
            return context.getSharedPreferences(context.getPackageName() + "_preferences", 4).getInt("config_model", b.DEFAULT.d());
        }

        @l
        public final b b(@l Context context) {
            Intrinsics.p(context, "context");
            try {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.o(applicationContext, "getApplicationContext(...)");
                return b.Companion.a(a(applicationContext));
            } catch (Exception e10) {
                a.f98365c.error("getEnvModelConfig(), Get config error. So return true.", e10);
                return b.RELEASE;
            }
        }

        public final boolean c(@l Context context) {
            Intrinsics.p(context, "context");
            try {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.o(applicationContext, "getApplicationContext(...)");
                return a(applicationContext) == b.TEST.d();
            } catch (Exception e10) {
                a.f98365c.error("isReleaseAppConfig(), Get config error. So return true.", e10);
                return true;
            }
        }

        public final void d(@l Context context, int i10) {
            Intrinsics.p(context, "context");
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getPackageName() + "_preferences", 4).edit();
            editorEdit.putInt("config_model", i10);
            editorEdit.commit();
        }

        public C1058a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ConfigPref.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lh9/a$b;", "", "", "value", "", "content", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "d", "()I", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Companion", "a", "TEST", "RELEASE", "DEFAULT", "PRE_RELEASE", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        @l
        public static final C1059a Companion;

        @l
        private final String content;
        private final int value;
        public static final b TEST = new b("TEST", 0, 1, "Test Url");
        public static final b RELEASE = new b("RELEASE", 1, 2, "Release Url");
        public static final b DEFAULT = new b("DEFAULT", 2, 3, "Default Url");
        public static final b PRE_RELEASE = new b("PRE_RELEASE", 3, 4, "Pre-Release Url");

        /* JADX INFO: renamed from: h9.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConfigPref.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lh9/a$b$a;", "", "<init>", "()V", "", "value", "Lh9/a$b;", "a", "(I)Lh9/a$b;", "", "name", "b", "(Ljava/lang/String;)Lh9/a$b;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nConfigPref.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigPref.kt\ncom/sand/airdroidkid/common/pref/ConfigPref$EnvModel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n295#2,2:65\n295#2,2:67\n*S KotlinDebug\n*F\n+ 1 ConfigPref.kt\ncom/sand/airdroidkid/common/pref/ConfigPref$EnvModel$Companion\n*L\n15#1:65,2\n16#1:67,2\n*E\n"})
        public static final class C1059a {
            private C1059a() {
            }

            @l
            public final b a(int i10) {
                b next;
                Iterator<b> it = b.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.d() == i10) {
                        break;
                    }
                }
                b bVar = next;
                return bVar == null ? b.RELEASE : bVar;
            }

            @l
            public final b b(@l String name) {
                b next;
                Intrinsics.p(name, "name");
                Iterator<b> it = b.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.g(next.name(), name)) {
                        break;
                    }
                }
                b bVar = next;
                return bVar == null ? b.RELEASE : bVar;
            }

            public C1059a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = EnumEntriesKt.c(bVarArrA);
            Companion = new C1059a();
        }

        private b(String str, int i10, int i11, String str2) {
            this.value = i11;
            this.content = str2;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{TEST, RELEASE, DEFAULT, PRE_RELEASE};
        }

        @l
        public static EnumEntries<b> c() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @l
        public final String b() {
            return this.content;
        }

        public final int d() {
            return this.value;
        }
    }
}