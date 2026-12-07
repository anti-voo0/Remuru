package la;

import com.sand.airdroidkid.common.requests.provider.n;
import com.sand.airdroidkids.requests.FraudBlacklistConfigHttpHandler;
import com.sand.airdroidkids.requests.IpDetectHttpHandler;
import com.sand.airdroidkids.requests.KidBindHttpHandler;
import com.sand.airdroidkids.requests.KidCheckPasswordHttpHandler;
import com.sand.airdroidkids.requests.KidCommonNoticeHttpHandler;
import com.sand.airdroidkids.requests.KidContentManageAppHttpHandler;
import com.sand.airdroidkids.requests.KidContentManageSubscribeTextHttpHandler;
import com.sand.airdroidkids.requests.KidContentManageTextHttpHandler;
import com.sand.airdroidkids.requests.KidGetAppTypeHttpHandler;
import com.sand.airdroidkids.requests.KidGetBindStatusHttpHandler;
import com.sand.airdroidkids.requests.KidGetGeofenceListHttpHandler;
import com.sand.airdroidkids.requests.KidGetGlobalRuleHttpHandler;
import com.sand.airdroidkids.requests.KidGetLastUploadInfoTimeHttpHandler;
import com.sand.airdroidkids.requests.KidGetNotificationFilterRuleHttpHandler;
import com.sand.airdroidkids.requests.KidGetParentPinCodeHttpHandler;
import com.sand.airdroidkids.requests.KidGetRuleHttpHandler;
import com.sand.airdroidkids.requests.KidGetTempRuleHttpHandler;
import com.sand.airdroidkids.requests.KidInitDeviceHttpHandler;
import com.sand.airdroidkids.requests.KidRestoreConnectionHttpHandler;
import com.sand.airdroidkids.requests.KidSendActivityContentDetectHistoryHttpHandler;
import com.sand.airdroidkids.requests.KidSendAlertHttpHandler;
import com.sand.airdroidkids.requests.KidSendContentDetectAlertHttpHandler;
import com.sand.airdroidkids.requests.KidSendDoDisableHttpHandler;
import com.sand.airdroidkids.requests.KidSendDoEnableHttpHandler;
import com.sand.airdroidkids.requests.KidSendOpenHttpHandler;
import com.sand.airdroidkids.requests.KidSendTDStatDataHttpHandler;
import com.sand.airdroidkids.requests.KidUpdateDeviceAccessHttpHandler;
import com.sand.airdroidkids.requests.KidUpdateDeviceInfoHttpHandler;
import com.sand.airdroidkids.requests.KidUploadDataUsageHttpHandler;
import com.sand.airdroidkids.requests.KidUploadDeviceInfoChangeEventHttpHandler;
import com.sand.airdroidkids.requests.StsDataConfigHttpHandler;
import com.sand.airdroidkids.requests.StsDataHttpHandler;
import com.sand.airdroidkids.requests.c0;
import com.sand.airdroidkids.requests.c3;
import com.sand.airdroidkids.requests.e0;
import com.sand.airdroidkids.requests.g;
import com.sand.airdroidkids.requests.h1;
import com.sand.airdroidkids.requests.j3;
import com.sand.airdroidkids.requests.k0;
import com.sand.airdroidkids.requests.l3;
import com.sand.airdroidkids.requests.m0;
import com.sand.airdroidkids.requests.m1;
import com.sand.airdroidkids.requests.n3;
import com.sand.airdroidkids.requests.o0;
import com.sand.airdroidkids.requests.s1;
import com.sand.airdroidkids.requests.s2;
import com.sand.airdroidkids.requests.u0;
import com.sand.airdroidkids.requests.u2;
import com.sand.airdroidkids.requests.u3;
import com.sand.airdroidkids.requests.v1;
import com.sand.airdroidkids.requests.w0;
import com.sand.airdroidkids.requests.w2;
import com.sand.airdroidkids.requests.w3;
import com.sand.airdroidkids.requests.x;
import com.sand.airdroidkids.requests.x1;
import com.sand.airdroidkids.requests.y0;
import com.sand.airdroidkids.requests.z;
import com.sand.airdroidkids.requests.z1;
import com.sand.airdroidkids.requests.z2;
import com.sand.airdroidkids.requests.z3;
import dagger.h;
import kotlin.Metadata;
import ob.d;
import qd.l;

/* JADX INFO: compiled from: KidCloudHandlerGeneratedModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ô\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\u0003\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0012H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0015H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0018H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001bH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001eH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020!H'¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020$H'¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020'H'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020*H'¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020-H'¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000200H'¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000203H'¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000206H'¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000209H'¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020<H'¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020?H'¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020BH'¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020EH'¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020HH'¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020KH'¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020NH'¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020QH'¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020TH'¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020WH'¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020ZH'¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020]H'¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020`H'¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020cH'¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020fH'¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020iH'¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020lH'¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020oH'¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020rH'¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020uH'¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020xH'¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020{H'¢\u0006\u0004\b|\u0010}J\u0018\u0010\u007f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020~H'¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0081\u0001H'¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0084\u0001H'¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0087\u0001H'¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u008a\u0001H'¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u008d\u0001H'¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0091\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0090\u0001H'¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0093\u0001H'¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0096\u0001H'¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u0099\u0001H'¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001b\u0010\u009d\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u009c\u0001H'¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001b\u0010 \u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030\u009f\u0001H'¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001b\u0010£\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030¢\u0001H'¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¦\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030¥\u0001H'¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001b\u0010©\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030¨\u0001H'¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001b\u0010¬\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030«\u0001H'¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001b\u0010¯\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030®\u0001H'¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001b\u0010²\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030±\u0001H'¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001b\u0010µ\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030´\u0001H'¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001b\u0010¸\u0001\u001a\u00020\u00042\u0007\u0010\u0003\u001a\u00030·\u0001H'¢\u0006\u0006\b¸\u0001\u0010¹\u0001¨\u0006º\u0001À\u0006\u0003"}, d2 = {"Lla/a;", "", "Lcom/sand/airdroidkids/requests/KidBindHttpHandler;", "h", "Lcom/sand/airdroidkid/common/requests/base/a;", "W", "(Lcom/sand/airdroidkids/requests/KidBindHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidCheckPasswordHttpHandler;", "(Lcom/sand/airdroidkids/requests/KidCheckPasswordHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidCommonNoticeHttpHandler;", "Z", "(Lcom/sand/airdroidkids/requests/KidCommonNoticeHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/c0;", "a", "(Lcom/sand/airdroidkids/requests/c0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/e0;", "b0", "(Lcom/sand/airdroidkids/requests/e0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetAppTypeHttpHandler;", "g0", "(Lcom/sand/airdroidkids/requests/KidGetAppTypeHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetBindStatusHttpHandler;", "u", "(Lcom/sand/airdroidkids/requests/KidGetBindStatusHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/k0;", "k", "(Lcom/sand/airdroidkids/requests/k0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/m0;", "Y", "(Lcom/sand/airdroidkids/requests/m0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidContentManageAppHttpHandler;", "i", "(Lcom/sand/airdroidkids/requests/KidContentManageAppHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidContentManageSubscribeTextHttpHandler;", "T", "(Lcom/sand/airdroidkids/requests/KidContentManageSubscribeTextHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidContentManageTextHttpHandler;", "b", "(Lcom/sand/airdroidkids/requests/KidContentManageTextHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/o0;", "e", "(Lcom/sand/airdroidkids/requests/o0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/FraudBlacklistConfigHttpHandler;", "G", "(Lcom/sand/airdroidkids/requests/FraudBlacklistConfigHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetGeofenceListHttpHandler;", "P", "(Lcom/sand/airdroidkids/requests/KidGetGeofenceListHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/u0;", "f", "(Lcom/sand/airdroidkids/requests/u0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/w0;", "B", "(Lcom/sand/airdroidkids/requests/w0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/y0;", "f0", "(Lcom/sand/airdroidkids/requests/y0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetLastUploadInfoTimeHttpHandler;", "I", "(Lcom/sand/airdroidkids/requests/KidGetLastUploadInfoTimeHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetGlobalRuleHttpHandler;", "K", "(Lcom/sand/airdroidkids/requests/KidGetGlobalRuleHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetRuleHttpHandler;", "i0", "(Lcom/sand/airdroidkids/requests/KidGetRuleHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetTempRuleHttpHandler;", "F", "(Lcom/sand/airdroidkids/requests/KidGetTempRuleHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetNotificationFilterRuleHttpHandler;", "c0", "(Lcom/sand/airdroidkids/requests/KidGetNotificationFilterRuleHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/h1;", "w", "(Lcom/sand/airdroidkids/requests/h1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/StsDataConfigHttpHandler;", "N", "(Lcom/sand/airdroidkids/requests/StsDataConfigHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/m1;", "R", "(Lcom/sand/airdroidkids/requests/m1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidInitDeviceHttpHandler;", "U", "(Lcom/sand/airdroidkids/requests/KidInitDeviceHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/IpDetectHttpHandler;", "j", "(Lcom/sand/airdroidkids/requests/IpDetectHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/x;", "q", "(Lcom/sand/airdroidkids/requests/x;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/z;", "D", "(Lcom/sand/airdroidkids/requests/z;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/z1;", "Q", "(Lcom/sand/airdroidkids/requests/z1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidGetParentPinCodeHttpHandler;", "e0", "(Lcom/sand/airdroidkids/requests/KidGetParentPinCodeHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/s1;", "t", "(Lcom/sand/airdroidkids/requests/s1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/s2;", "s", "(Lcom/sand/airdroidkids/requests/s2;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/u2;", "A", "(Lcom/sand/airdroidkids/requests/u2;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/v1;", "d", "(Lcom/sand/airdroidkids/requests/v1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/x1;", "O", "(Lcom/sand/airdroidkids/requests/x1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendActivityContentDetectHistoryHttpHandler;", "L", "(Lcom/sand/airdroidkids/requests/KidSendActivityContentDetectHistoryHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendAlertHttpHandler;", "h0", "(Lcom/sand/airdroidkids/requests/KidSendAlertHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendContentDetectAlertHttpHandler;", "m", "(Lcom/sand/airdroidkids/requests/KidSendContentDetectAlertHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendDoDisableHttpHandler;", "a0", "(Lcom/sand/airdroidkids/requests/KidSendDoDisableHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendDoEnableHttpHandler;", "y", "(Lcom/sand/airdroidkids/requests/KidSendDoEnableHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendOpenHttpHandler;", "E", "(Lcom/sand/airdroidkids/requests/KidSendOpenHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidRestoreConnectionHttpHandler;", "V", "(Lcom/sand/airdroidkids/requests/KidRestoreConnectionHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidSendTDStatDataHttpHandler;", "v", "(Lcom/sand/airdroidkids/requests/KidSendTDStatDataHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/StsDataHttpHandler;", "r", "(Lcom/sand/airdroidkids/requests/StsDataHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/w2;", "J", "(Lcom/sand/airdroidkids/requests/w2;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/j3;", "p", "(Lcom/sand/airdroidkids/requests/j3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/z2;", "H", "(Lcom/sand/airdroidkids/requests/z2;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidUploadDataUsageHttpHandler;", "X", "(Lcom/sand/airdroidkids/requests/KidUploadDataUsageHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/l3;", "z", "(Lcom/sand/airdroidkids/requests/l3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidUpdateDeviceAccessHttpHandler;", "C", "(Lcom/sand/airdroidkids/requests/KidUpdateDeviceAccessHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidUpdateDeviceInfoHttpHandler;", "g", "(Lcom/sand/airdroidkids/requests/KidUpdateDeviceInfoHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/KidUploadDeviceInfoChangeEventHttpHandler;", "d0", "(Lcom/sand/airdroidkids/requests/KidUploadDeviceInfoChangeEventHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/a;", "S", "(Lcom/sand/airdroidkids/requests/a;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/u3;", "x", "(Lcom/sand/airdroidkids/requests/u3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/c3;", "M", "(Lcom/sand/airdroidkids/requests/c3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/g;", "c", "(Lcom/sand/airdroidkids/requests/g;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/n3;", "o", "(Lcom/sand/airdroidkids/requests/n3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/w3;", "l", "(Lcom/sand/airdroidkids/requests/w3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkids/requests/z3;", "n", "(Lcom/sand/airdroidkids/requests/z3;)Lcom/sand/airdroidkid/common/requests/base/a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@h
public interface a {
    @dagger.a
    @c(n.KID_SOS_UPDATE_EVENT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a A(@l u2 u2Var);

    @dagger.a
    @c(n.GET_IMAGE_DETECT_POLICY)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a B(@l w0 w0Var);

    @dagger.a
    @c(n.UPLOAD_DEVICE_ACCESS)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a C(@l KidUpdateDeviceAccessHttpHandler kidUpdateDeviceAccessHttpHandler);

    @dagger.a
    @c(n.KID_DEVICE_EVENT_ACK)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a D(@l z zVar);

    @dagger.a
    @c(n.SEND_OPEN_APP_STAT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a E(@l KidSendOpenHttpHandler kidSendOpenHttpHandler);

    @dagger.a
    @c(n.GET_LIMIT_TEMP_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a F(@l KidGetTempRuleHttpHandler kidGetTempRuleHttpHandler);

    @dagger.a
    @c(n.GET_FRAUD_BLACK_LIST)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a G(@l FraudBlacklistConfigHttpHandler fraudBlacklistConfigHttpHandler);

    @dagger.a
    @c(n.UPLOAD_APP_LIST)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a H(@l z2 z2Var);

    @dagger.a
    @c(n.GET_LAST_UPDATE_DEVICE_INFO_TIME)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a I(@l KidGetLastUploadInfoTimeHttpHandler kidGetLastUploadInfoTimeHttpHandler);

    @dagger.a
    @c(n.TMP_DURATION_EXHAUSTED)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a J(@l w2 w2Var);

    @dagger.a
    @c(n.GET_LIMIT_GLOBAL_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a K(@l KidGetGlobalRuleHttpHandler kidGetGlobalRuleHttpHandler);

    @dagger.a
    @c(n.SEND_ACTIVITY_CONTENT_DETECT_HISTORY)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a L(@l KidSendActivityContentDetectHistoryHttpHandler kidSendActivityContentDetectHistoryHttpHandler);

    @dagger.a
    @c(n.UPLOAD_NOTIFICATION)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a M(@l c3 c3Var);

    @dagger.a
    @c(n.GET_STS_DATA)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a N(@l StsDataConfigHttpHandler stsDataConfigHttpHandler);

    @dagger.a
    @c(n.SAVE_FOCUS_MODE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a O(@l x1 x1Var);

    @dagger.a
    @c(n.GET_GEOFENCE_LIST)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a P(@l KidGetGeofenceListHttpHandler kidGetGeofenceListHttpHandler);

    @dagger.a
    @c(n.KID_DEVICE_SCHEDULED_RULE_SYNC_EVENT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a Q(@l z1 z1Var);

    @dagger.a
    @c(n.GET_USER_PAYMENT_INFO_FOR_ROBOT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a R(@l m1 m1Var);

    @dagger.a
    @c(n.UPLOAD_DRIVING_TRIPS)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a S(@l com.sand.airdroidkids.requests.a aVar);

    @dagger.a
    @c(n.GET_CONTENT_MANAGE_SUBSCRIBE_TEXT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a T(@l KidContentManageSubscribeTextHttpHandler kidContentManageSubscribeTextHttpHandler);

    @dagger.a
    @c(n.INIT_DEVICE_INFO)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a U(@l KidInitDeviceHttpHandler kidInitDeviceHttpHandler);

    @dagger.a
    @c(n.SEND_RESTORE_CONNECTION)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a V(@l KidRestoreConnectionHttpHandler kidRestoreConnectionHttpHandler);

    @dagger.a
    @c(n.BIND_PARENTAL_ACCOUNT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a W(@l KidBindHttpHandler kidBindHttpHandler);

    @dagger.a
    @c(n.UPLOAD_APP_USAGE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a X(@l KidUploadDataUsageHttpHandler kidUploadDataUsageHttpHandler);

    @dagger.a
    @c(n.GET_COMMUNICATION_SECURITY_POLICY)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a Y(@l m0 m0Var);

    @dagger.a
    @c(n.COMMON_NOTICE_PUSH)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a Z(@l KidCommonNoticeHttpHandler kidCommonNoticeHttpHandler);

    @dagger.a
    @c(n.GET_ALL_LIMIT_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a a(@l c0 c0Var);

    @dagger.a
    @c(n.SEND_DO_DISABLE_RESULT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a a0(@l KidSendDoDisableHttpHandler kidSendDoDisableHttpHandler);

    @dagger.a
    @c(n.GET_CONTENT_MANAGE_TEXT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a b(@l KidContentManageTextHttpHandler kidContentManageTextHttpHandler);

    @dagger.a
    @c(n.GET_APP_FEATURE_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a b0(@l e0 e0Var);

    @dagger.a
    @c(n.UPLOAD_POSITION)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a c(@l g gVar);

    @dagger.a
    @c(n.GET_NOTIFICATION_FILTER_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a c0(@l KidGetNotificationFilterRuleHttpHandler kidGetNotificationFilterRuleHttpHandler);

    @dagger.a
    @c(n.SAVE_CHILD_SETTING)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a d(@l v1 v1Var);

    @dagger.a
    @c(n.UPLOAD_DEVICE_INFO_CHANGE_EVENT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a d0(@l KidUploadDeviceInfoChangeEventHttpHandler kidUploadDeviceInfoChangeEventHttpHandler);

    @dagger.a
    @c(n.GET_DOMAIN_CATEGORY_PATCH)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a e(@l o0 o0Var);

    @dagger.a
    @c(n.KID_GET_PARENT_PIN_CODE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a e0(@l KidGetParentPinCodeHttpHandler kidGetParentPinCodeHttpHandler);

    @dagger.a
    @c(n.GET_HOT_DOMAINS)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a f(@l u0 u0Var);

    @dagger.a
    @c(n.GET_INSTANT_BLOCK_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a f0(@l y0 y0Var);

    @dagger.a
    @c(n.UPLOAD_DEVICE_INFO)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a g(@l KidUpdateDeviceInfoHttpHandler kidUpdateDeviceInfoHttpHandler);

    @dagger.a
    @c(n.GET_APP_TYPE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a g0(@l KidGetAppTypeHttpHandler kidGetAppTypeHttpHandler);

    @dagger.a
    @c(n.CHECK_PARENTAL_PASSWORD)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a h(@l KidCheckPasswordHttpHandler kidCheckPasswordHttpHandler);

    @dagger.a
    @c(n.SEND_ALERT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a h0(@l KidSendAlertHttpHandler kidSendAlertHttpHandler);

    @dagger.a
    @c(n.GET_CONTENT_MANAGE_RULE_2)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a i(@l KidContentManageAppHttpHandler kidContentManageAppHttpHandler);

    @dagger.a
    @c(n.GET_LIMIT_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a i0(@l KidGetRuleHttpHandler kidGetRuleHttpHandler);

    @dagger.a
    @c(n.IP_DETECT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a j(@l IpDetectHttpHandler ipDetectHttpHandler);

    @dagger.a
    @c(n.GET_CLASSIFY_DOMAIN)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a k(@l k0 k0Var);

    @dagger.a
    @c(n.UPLOAD_SNAPSHOT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a l(@l w3 w3Var);

    @dagger.a
    @c(n.SEND_CONTENT_DETECT_ALERT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a m(@l KidSendContentDetectAlertHttpHandler kidSendContentDetectAlertHttpHandler);

    @dagger.a
    @c(n.UPLOAD_URL_HISTORY)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a n(@l z3 z3Var);

    @dagger.a
    @c(n.UPLOAD_SMS_DATA)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a o(@l n3 n3Var);

    @dagger.a
    @c(n.UPDATE_LAST_IMAGE_DETECT_TIME)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a p(@l j3 j3Var);

    @dagger.a
    @c(n.KID_DEVICE_CONFIG)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a q(@l x xVar);

    @dagger.a
    @c(n.STS_DATA)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a r(@l StsDataHttpHandler stsDataHttpHandler);

    @dagger.a
    @c(n.KID_SOS_TRIGGER)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a s(@l s2 s2Var);

    @dagger.a
    @c(n.KID_SAVE_AVATAR)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a t(@l s1 s1Var);

    @dagger.a
    @c(n.GET_BIND_STATUS)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a u(@l KidGetBindStatusHttpHandler kidGetBindStatusHttpHandler);

    @dagger.a
    @c(n.SEND_TD_STAT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a v(@l KidSendTDStatDataHttpHandler kidSendTDStatDataHttpHandler);

    @dagger.a
    @c(n.GET_SCHEDULE_RULE)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a w(@l h1 h1Var);

    @dagger.a
    @c(n.UPLOAD_IMAGE_DETECT_RECORDS)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a x(@l u3 u3Var);

    @dagger.a
    @c(n.SEND_DO_ENABLE_RESULT)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a y(@l KidSendDoEnableHttpHandler kidSendDoEnableHttpHandler);

    @dagger.a
    @c(n.UPLOAD_CALL_LOG_DATA)
    @l
    @d
    com.sand.airdroidkid.common.requests.base.a z(@l l3 l3Var);
}