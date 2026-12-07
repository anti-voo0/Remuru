package l9;

import androidx.compose.animation.core.r1;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.dsl.p;
import androidx.constraintlayout.widget.f;
import com.google.gson.annotations.SerializedName;
import com.sand.airdroidkid.common.configs.app.a;
import com.sand.airdroidkid.common.requests.base.KidJsonableRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: STSResourceDownloadResultRecordHttpData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Ll9/b;", "", "<init>", "()V", "a", "b", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f111209a = 0;

    /* JADX INFO: compiled from: STSResourceDownloadResultRecordHttpData.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0014J\u009e\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0014J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010/R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b2\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b3\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b4\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b5\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b6\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b9\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b;\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b<\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b=\u0010\u0014¨\u0006>"}, d2 = {"Ll9/b$a;", "Lcom/sand/airdroidkid/common/requests/base/KidJsonableRequest;", "", "token", "", "deviceType", "deviceId", "uniqueId", "resourceType", "url", "checkSum", "", "downloadStartTime", "downloadEndTime", "result", "errorCode", "errorMsg", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Long;", "component9", "component10", "()Ljava/lang/Integer;", "component11", "component12", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ll9/b$a;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getToken", "setToken", "(Ljava/lang/String;)V", "I", "getDeviceType", "getDeviceId", "getUniqueId", "getResourceType", "getUrl", "getCheckSum", "Ljava/lang/Long;", "getDownloadStartTime", "getDownloadEndTime", "Ljava/lang/Integer;", "getResult", "getErrorCode", "getErrorMsg", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a extends KidJsonableRequest {
        public static final int $stable = 8;

        @SerializedName("check_sum")
        @m
        private final String checkSum;

        @SerializedName("device_id")
        @m
        private final String deviceId;

        @SerializedName("device_type")
        private final int deviceType;

        @SerializedName("download_endtime")
        @m
        private final Long downloadEndTime;

        @SerializedName("download_starttime")
        @m
        private final Long downloadStartTime;

        @SerializedName("error_code")
        @m
        private final String errorCode;

        @SerializedName("error_msg")
        @m
        private final String errorMsg;

        @SerializedName("resource_type")
        @m
        private final String resourceType;

        @SerializedName("result")
        @m
        private final Integer result;

        @SerializedName("ktoken")
        @m
        private String token;

        @SerializedName("unique_id")
        @m
        private final String uniqueId;

        @SerializedName("url")
        @m
        private final String url;

        public a() {
            this(null, 0, null, null, null, null, null, null, null, null, null, null, org.apache.tools.zip.d.f116354h2, null);
        }

        public static /* synthetic */ a copy$default(a aVar, String str, int i10, String str2, String str3, String str4, String str5, String str6, Long l10, Long l11, Integer num, String str7, String str8, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = aVar.token;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.deviceType;
            }
            if ((i11 & 4) != 0) {
                str2 = aVar.deviceId;
            }
            if ((i11 & 8) != 0) {
                str3 = aVar.uniqueId;
            }
            if ((i11 & 16) != 0) {
                str4 = aVar.resourceType;
            }
            if ((i11 & 32) != 0) {
                str5 = aVar.url;
            }
            if ((i11 & 64) != 0) {
                str6 = aVar.checkSum;
            }
            if ((i11 & 128) != 0) {
                l10 = aVar.downloadStartTime;
            }
            if ((i11 & 256) != 0) {
                l11 = aVar.downloadEndTime;
            }
            if ((i11 & 512) != 0) {
                num = aVar.result;
            }
            if ((i11 & 1024) != 0) {
                str7 = aVar.errorCode;
            }
            if ((i11 & 2048) != 0) {
                str8 = aVar.errorMsg;
            }
            String str9 = str7;
            String str10 = str8;
            Long l12 = l11;
            Integer num2 = num;
            String str11 = str6;
            Long l13 = l10;
            String str12 = str4;
            String str13 = str5;
            return aVar.copy(str, i10, str2, str3, str12, str13, str11, l13, l12, num2, str9, str10);
        }

        @m
        public final String component1() {
            return this.token;
        }

        @m
        public final Integer component10() {
            return this.result;
        }

        @m
        public final String component11() {
            return this.errorCode;
        }

        @m
        public final String component12() {
            return this.errorMsg;
        }

        public final int component2() {
            return this.deviceType;
        }

        @m
        public final String component3() {
            return this.deviceId;
        }

        @m
        public final String component4() {
            return this.uniqueId;
        }

        @m
        public final String component5() {
            return this.resourceType;
        }

        @m
        public final String component6() {
            return this.url;
        }

        @m
        public final String component7() {
            return this.checkSum;
        }

        @m
        public final Long component8() {
            return this.downloadStartTime;
        }

        @m
        public final Long component9() {
            return this.downloadEndTime;
        }

        @l
        public final a copy(@m String str, int i10, @m String str2, @m String str3, @m String str4, @m String str5, @m String str6, @m Long l10, @m Long l11, @m Integer num, @m String str7, @m String str8) {
            return new a(str, i10, str2, str3, str4, str5, str6, l10, l11, num, str7, str8);
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.token, aVar.token) && this.deviceType == aVar.deviceType && Intrinsics.g(this.deviceId, aVar.deviceId) && Intrinsics.g(this.uniqueId, aVar.uniqueId) && Intrinsics.g(this.resourceType, aVar.resourceType) && Intrinsics.g(this.url, aVar.url) && Intrinsics.g(this.checkSum, aVar.checkSum) && Intrinsics.g(this.downloadStartTime, aVar.downloadStartTime) && Intrinsics.g(this.downloadEndTime, aVar.downloadEndTime) && Intrinsics.g(this.result, aVar.result) && Intrinsics.g(this.errorCode, aVar.errorCode) && Intrinsics.g(this.errorMsg, aVar.errorMsg);
        }

        @m
        public final String getCheckSum() {
            return this.checkSum;
        }

        @m
        public final String getDeviceId() {
            return this.deviceId;
        }

        public final int getDeviceType() {
            return this.deviceType;
        }

        @m
        public final Long getDownloadEndTime() {
            return this.downloadEndTime;
        }

        @m
        public final Long getDownloadStartTime() {
            return this.downloadStartTime;
        }

        @m
        public final String getErrorCode() {
            return this.errorCode;
        }

        @m
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        @m
        public final String getResourceType() {
            return this.resourceType;
        }

        @m
        public final Integer getResult() {
            return this.result;
        }

        @m
        public final String getToken() {
            return this.token;
        }

        @m
        public final String getUniqueId() {
            return this.uniqueId;
        }

        @m
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.token;
            int iA = r1.a(this.deviceType, (str == null ? 0 : str.hashCode()) * 31, 31);
            String str2 = this.deviceId;
            int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.uniqueId;
            int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.resourceType;
            int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.url;
            int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.checkSum;
            int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Long l10 = this.downloadStartTime;
            int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
            Long l11 = this.downloadEndTime;
            int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
            Integer num = this.result;
            int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
            String str7 = this.errorCode;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.errorMsg;
            return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
        }

        public final void setToken(@m String str) {
            this.token = str;
        }

        @l
        public String toString() {
            String str = this.token;
            int i10 = this.deviceType;
            String str2 = this.deviceId;
            String str3 = this.uniqueId;
            String str4 = this.resourceType;
            String str5 = this.url;
            String str6 = this.checkSum;
            Long l10 = this.downloadStartTime;
            Long l11 = this.downloadEndTime;
            Integer num = this.result;
            String str7 = this.errorCode;
            String str8 = this.errorMsg;
            StringBuilder sbA = f.a("Request(token=", str, ", deviceType=", i10, ", deviceId=");
            p.a(sbA, str2, ", uniqueId=", str3, ", resourceType=");
            p.a(sbA, str4, ", url=", str5, ", checkSum=");
            sbA.append(str6);
            sbA.append(", downloadStartTime=");
            sbA.append(l10);
            sbA.append(", downloadEndTime=");
            sbA.append(l11);
            sbA.append(", result=");
            sbA.append(num);
            sbA.append(", errorCode=");
            return androidx.fragment.app.c.a(sbA, str7, ", errorMsg=", str8, ")");
        }

        public a(@m String str, int i10, @m String str2, @m String str3, @m String str4, @m String str5, @m String str6, @m Long l10, @m Long l11, @m Integer num, @m String str7, @m String str8) {
            this.token = str;
            this.deviceType = i10;
            this.deviceId = str2;
            this.uniqueId = str3;
            this.resourceType = str4;
            this.url = str5;
            this.checkSum = str6;
            this.downloadStartTime = l10;
            this.downloadEndTime = l11;
            this.result = num;
            this.errorCode = str7;
            this.errorMsg = str8;
        }

        public /* synthetic */ a(String str, int i10, String str2, String str3, String str4, String str5, String str6, Long l10, Long l11, Integer num, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? a.c.DEVICE_TYPE_KID_CHILD_ANDROID.b() : i10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : l10, (i11 & 256) != 0 ? null : l11, (i11 & 512) != 0 ? null : num, (i11 & 1024) != 0 ? "0" : str7, (i11 & 2048) != 0 ? null : str8);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: l9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: STSResourceDownloadResultRecordHttpData.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Ll9/b$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "IMAGE_DETECT_MODEL", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnumC1208b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC1208b[] $VALUES;
        public static final EnumC1208b IMAGE_DETECT_MODEL;

        @l
        private final String value;

        static {
            EnumC1208b enumC1208b = new EnumC1208b("IMAGE_DETECT_MODEL", 0, "kid_nsfw");
            IMAGE_DETECT_MODEL = enumC1208b;
            EnumC1208b[] enumC1208bArr = {enumC1208b};
            $VALUES = enumC1208bArr;
            $ENTRIES = EnumEntriesKt.c(enumC1208bArr);
        }

        private EnumC1208b(String str, int i10, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ EnumC1208b[] a() {
            return new EnumC1208b[]{IMAGE_DETECT_MODEL};
        }

        @l
        public static EnumEntries<EnumC1208b> b() {
            return $ENTRIES;
        }

        public static EnumC1208b valueOf(String str) {
            return (EnumC1208b) Enum.valueOf(EnumC1208b.class, str);
        }

        public static EnumC1208b[] values() {
            return (EnumC1208b[]) $VALUES.clone();
        }

        @l
        public final String c() {
            return this.value;
        }
    }
}