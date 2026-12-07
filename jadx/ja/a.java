package ja;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidGuidePageEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lja/a;", "", "Lja/a$a;", "action", "<init>", "(Lja/a$a;)V", "a", "Lja/a$a;", "()Lja/a$a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f104012b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final EnumC1151a f104013a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ja.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KidGuidePageEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lja/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "BIND_STATE_CHANGED", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnumC1151a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC1151a[] $VALUES;
        public static final EnumC1151a BIND_STATE_CHANGED;

        static {
            EnumC1151a enumC1151a = new EnumC1151a("BIND_STATE_CHANGED", 0);
            BIND_STATE_CHANGED = enumC1151a;
            EnumC1151a[] enumC1151aArr = {enumC1151a};
            $VALUES = enumC1151aArr;
            $ENTRIES = EnumEntriesKt.c(enumC1151aArr);
        }

        private EnumC1151a(String str, int i10) {
        }

        private static final /* synthetic */ EnumC1151a[] a() {
            return new EnumC1151a[]{BIND_STATE_CHANGED};
        }

        @l
        public static EnumEntries<EnumC1151a> b() {
            return $ENTRIES;
        }

        public static EnumC1151a valueOf(String str) {
            return (EnumC1151a) Enum.valueOf(EnumC1151a.class, str);
        }

        public static EnumC1151a[] values() {
            return (EnumC1151a[]) $VALUES.clone();
        }
    }

    public a(@l EnumC1151a action) {
        Intrinsics.p(action, "action");
        this.f104013a = action;
    }

    @l
    public final EnumC1151a a() {
        return this.f104013a;
    }
}