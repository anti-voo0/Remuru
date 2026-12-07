package g9;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KidMainActivityScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lg9/a;", "", "", "index", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "Companion", "a", "KidMainPage", "ChatRoomListPage", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @l
    public static final C1055a Companion;
    private final int index;
    public static final a KidMainPage = new a("KidMainPage", 0, 0);
    public static final a ChatRoomListPage = new a("ChatRoomListPage", 1, 1);

    /* JADX INFO: renamed from: g9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KidMainActivityScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lg9/a$a;", "", "<init>", "()V", "", "Lg9/a;", "a", "(I)Lg9/a;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nKidMainActivityScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidMainActivityScreen.kt\ncom/sand/airdroidkid/common/navigation/KidMainActivityScreen$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n295#2,2:13\n*S KotlinDebug\n*F\n+ 1 KidMainActivityScreen.kt\ncom/sand/airdroidkid/common/navigation/KidMainActivityScreen$Companion\n*L\n9#1:13,2\n*E\n"})
    public static final class C1055a {
        private C1055a() {
        }

        @l
        public final a a(int i10) {
            a next;
            Iterator<a> it = a.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.c() == i10) {
                    break;
                }
            }
            a aVar = next;
            return aVar == null ? a.KidMainPage : aVar;
        }

        public C1055a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = EnumEntriesKt.c(aVarArrA);
        Companion = new C1055a();
    }

    private a(String str, int i10, int i11) {
        this.index = i11;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{KidMainPage, ChatRoomListPage};
    }

    @l
    public static EnumEntries<a> b() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int c() {
        return this.index;
    }
}