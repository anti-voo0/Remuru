package androidx.room;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RoomWarnings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/room/m2;", "", "<init>", "()V", "a", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f62446b = "ROOM_QUERY_MISMATCH";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f62447c = "ROOM_CURSOR_MISMATCH";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f62448d = "ROOM_TYPE_DOES_NOT_IMPLEMENT_EQUALS_HASHCODE";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f62449e = "ROOM_MISSING_JAVA_TMP_DIR";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f62450f = "ROOM_CANNOT_CREATE_VERIFICATION_DATABASE";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f62451g = "ROOM_EMBEDDED_PRIMARY_KEY_IS_DROPPED";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f62452h = "ROOM_EMBEDDED_INDEX_IS_DROPPED";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f62453i = "ROOM_EMBEDDED_ENTITY_INDEX_IS_DROPPED";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final String f62454j = "ROOM_PARENT_INDEX_IS_DROPPED";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final String f62455k = "ROOM_PARENT_FIELD_INDEX_IS_DROPPED";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final String f62456l = "ROOM_RELATION_TYPE_MISMATCH";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final String f62457m = "ROOM_MISSING_SCHEMA_LOCATION";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final String f62458n = "ROOM_MISSING_FOREIGN_KEY_CHILD_INDEX";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final String f62459o = "MISSING_INDEX_ON_JUNCTION";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final String f62460p = "ROOM_DEFAULT_CONSTRUCTOR";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final String f62461q = "ROOM_RELATION_QUERY_WITHOUT_TRANSACTION";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final String f62462r = "ROOM_MISMATCHED_GETTER_TYPE";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final String f62463s = "ROOM_MISMATCHED_SETTER_TYPE";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final String f62464t = "ROOM_AMBIGUOUS_COLUMN_IN_RESULT";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final String f62465u = "ROOM_UNNECESSARY_NULLABILITY_IN_DAO_RETURN_TYPE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f62445a = new a();

    /* JADX INFO: compiled from: RoomWarnings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Landroidx/room/m2$a;", "", "<init>", "()V", "", "CURSOR_MISMATCH", "Ljava/lang/String;", "a", "QUERY_MISMATCH", "DOES_NOT_IMPLEMENT_EQUALS_HASHCODE", "MISSING_JAVA_TMP_DIR", "CANNOT_CREATE_VERIFICATION_DATABASE", "PRIMARY_KEY_FROM_EMBEDDED_IS_DROPPED", "INDEX_FROM_EMBEDDED_FIELD_IS_DROPPED", "INDEX_FROM_EMBEDDED_ENTITY_IS_DROPPED", "INDEX_FROM_PARENT_IS_DROPPED", "INDEX_FROM_PARENT_FIELD_IS_DROPPED", "RELATION_TYPE_MISMATCH", "MISSING_SCHEMA_LOCATION", "MISSING_INDEX_ON_FOREIGN_KEY_CHILD", "MISSING_INDEX_ON_JUNCTION", "DEFAULT_CONSTRUCTOR", "RELATION_QUERY_WITHOUT_TRANSACTION", "MISMATCHED_GETTER", "MISMATCHED_SETTER", "AMBIGUOUS_COLUMN_IN_RESULT", "UNNECESSARY_NULLABILITY_IN_DAO_RETURN_TYPE", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @Deprecated(message = "Replaced by QUERY_MISMATCH.", replaceWith = @ReplaceWith(expression = "QUERY_MISMATCH", imports = {}))
        public static /* synthetic */ void a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Deprecated(message = "This type should not be instantiated as it contains only static methods. ")
    public m2() {
    }
}