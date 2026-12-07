package m9;

import com.sand.airdroidkid.common.im.IMS3MultiPartFileUploadAuthHttpHandler;
import com.sand.airdroidkid.common.im.IMS3MultiPartFileUploadCompleteHttpHandler;
import com.sand.airdroidkid.common.im.r3;
import com.sand.airdroidkid.common.im.z;
import com.sand.airdroidkid.common.requests.AbTestRecordCollectHttpHandler;
import com.sand.airdroidkid.common.requests.BatchGetRemoteConfigHttpHandler;
import com.sand.airdroidkid.common.requests.GlobalConfigHttpHandler;
import com.sand.airdroidkid.common.requests.ParentFeatureSuccessHttpHandler;
import com.sand.airdroidkid.common.requests.RegionRoutingHttpHandler;
import com.sand.airdroidkid.common.requests.a0;
import com.sand.airdroidkid.common.requests.a1;
import com.sand.airdroidkid.common.requests.c0;
import com.sand.airdroidkid.common.requests.e0;
import com.sand.airdroidkid.common.requests.g0;
import com.sand.airdroidkid.common.requests.i0;
import com.sand.airdroidkid.common.requests.i1;
import com.sand.airdroidkid.common.requests.n0;
import com.sand.airdroidkid.common.requests.o1;
import com.sand.airdroidkid.common.requests.q1;
import com.sand.airdroidkid.common.requests.t1;
import com.sand.airdroidkid.common.requests.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: CommonCloudHandlerGeneratedModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0013H'¢\u0006\u0004\b\u0003\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0015H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0018H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001bH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001eH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020!H'¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020$H'¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020'H'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020*H'¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020-H'¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000200H'¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000203H'¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000206H'¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u000209H'¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020<H'¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020?H'¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020BH'¢\u0006\u0004\bC\u0010D¨\u0006EÀ\u0006\u0003"}, d2 = {"Lm9/b;", "", "Lcom/sand/airdroidkid/common/requests/AbTestRecordCollectHttpHandler;", "h", "Lcom/sand/airdroidkid/common/requests/base/a;", "p", "(Lcom/sand/airdroidkid/common/requests/AbTestRecordCollectHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/h;", "l", "(Lcom/sand/airdroidkid/common/requests/h;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/o1;", "m", "(Lcom/sand/airdroidkid/common/requests/o1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/ParentFeatureSuccessHttpHandler;", "o", "(Lcom/sand/airdroidkid/common/requests/ParentFeatureSuccessHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/GlobalConfigHttpHandler;", "j", "(Lcom/sand/airdroidkid/common/requests/GlobalConfigHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/a0;", "(Lcom/sand/airdroidkid/common/requests/a0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/im/z;", "t", "(Lcom/sand/airdroidkid/common/im/z;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/c0;", "r", "(Lcom/sand/airdroidkid/common/requests/c0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/im/IMS3MultiPartFileUploadAuthHttpHandler;", "d", "(Lcom/sand/airdroidkid/common/im/IMS3MultiPartFileUploadAuthHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/im/IMS3MultiPartFileUploadCompleteHttpHandler;", "s", "(Lcom/sand/airdroidkid/common/im/IMS3MultiPartFileUploadCompleteHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/g0;", "g", "(Lcom/sand/airdroidkid/common/requests/g0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/e0;", "n", "(Lcom/sand/airdroidkid/common/requests/e0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/i0;", "b", "(Lcom/sand/airdroidkid/common/requests/i0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/y0;", "q", "(Lcom/sand/airdroidkid/common/requests/y0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/a1;", "c", "(Lcom/sand/airdroidkid/common/requests/a1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/BatchGetRemoteConfigHttpHandler;", "e", "(Lcom/sand/airdroidkid/common/requests/BatchGetRemoteConfigHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/i1;", "u", "(Lcom/sand/airdroidkid/common/requests/i1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/RegionRoutingHttpHandler;", "v", "(Lcom/sand/airdroidkid/common/requests/RegionRoutingHttpHandler;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/n0;", "a", "(Lcom/sand/airdroidkid/common/requests/n0;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/q1;", "f", "(Lcom/sand/airdroidkid/common/requests/q1;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/im/r3;", "i", "(Lcom/sand/airdroidkid/common/im/r3;)Lcom/sand/airdroidkid/common/requests/base/a;", "Lcom/sand/airdroidkid/common/requests/t1;", "k", "(Lcom/sand/airdroidkid/common/requests/t1;)Lcom/sand/airdroidkid/common/requests/base/a;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@dagger.h
public interface b {
    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.STAT_KID_REFERRER)
    com.sand.airdroidkid.common.requests.base.a a(@l n0 n0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_KID_FREE_TRIAL_CONFIG)
    com.sand.airdroidkid.common.requests.base.a b(@l i0 i0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_PARENT_FREE_TRIAL_REMAIN)
    com.sand.airdroidkid.common.requests.base.a c(@l a1 a1Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_S3_MULTIPART_FILE_UPLOAD_AUTH)
    com.sand.airdroidkid.common.requests.base.a d(@l IMS3MultiPartFileUploadAuthHttpHandler iMS3MultiPartFileUploadAuthHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_REMOTE_CONFIG)
    com.sand.airdroidkid.common.requests.base.a e(@l BatchGetRemoteConfigHttpHandler batchGetRemoteConfigHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.UPDATE_COMMON_SETTINGS)
    com.sand.airdroidkid.common.requests.base.a f(@l q1 q1Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_TOKEN)
    com.sand.airdroidkid.common.requests.base.a g(@l g0 g0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_ADDRESS)
    com.sand.airdroidkid.common.requests.base.a h(@l a0 a0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.URL_RENEWAL)
    com.sand.airdroidkid.common.requests.base.a i(@l r3 r3Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_GLOBAL_CONFIG)
    com.sand.airdroidkid.common.requests.base.a j(@l GlobalConfigHttpHandler globalConfigHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.WEBRTC_FPS_UPLOAD)
    com.sand.airdroidkid.common.requests.base.a k(@l t1 t1Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.AVATAR_AUTH)
    com.sand.airdroidkid.common.requests.base.a l(@l com.sand.airdroidkid.common.requests.h hVar);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.DOWNLOAD_RESULT_STS_DATA)
    com.sand.airdroidkid.common.requests.base.a m(@l o1 o1Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_VOIP_DATA_INFO)
    com.sand.airdroidkid.common.requests.base.a n(@l e0 e0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.FEATURE_CONNECT_SUCCESS)
    com.sand.airdroidkid.common.requests.base.a o(@l ParentFeatureSuccessHttpHandler parentFeatureSuccessHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.AB_TEST_RECORD_COLLECT)
    com.sand.airdroidkid.common.requests.base.a p(@l AbTestRecordCollectHttpHandler abTestRecordCollectHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_PARENT_FREE_TRIAL_CONFIG)
    com.sand.airdroidkid.common.requests.base.a q(@l y0 y0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_OFFLINE_MSG_COUNT)
    com.sand.airdroidkid.common.requests.base.a r(@l c0 c0Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_S3_MULTIPART_FILE_UPLOAD_COMPLETE)
    com.sand.airdroidkid.common.requests.base.a s(@l IMS3MultiPartFileUploadCompleteHttpHandler iMS3MultiPartFileUploadCompleteHttpHandler);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.GET_IM_FILE_UPLOAD_AUTH)
    com.sand.airdroidkid.common.requests.base.a t(@l z zVar);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.PARENTAL_VOIP_LOG)
    com.sand.airdroidkid.common.requests.base.a u(@l i1 i1Var);

    @dagger.a
    @l
    @ob.d
    @e(com.sand.airdroidkid.common.requests.provider.l.REGION_ROUTING)
    com.sand.airdroidkid.common.requests.base.a v(@l RegionRoutingHttpHandler regionRoutingHttpHandler);
}