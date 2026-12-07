package c9;

import com.sand.airdroidkid.common.base.SandWebViewJavaScriptInterface;
import com.sand.airdroidkid.common.components.GoogleLocationManager;
import com.sand.airdroidkid.common.feedback.BaseSettingFeedbackActivity;
import com.sand.airdroidkid.common.settings.ClearCacheActivity;
import com.sand.airdroidkid.common.ui.base.BaseAboutActivity;
import com.sand.airdroidkid.common.ui.base.BaseActivity;
import com.sand.airdroidkid.common.ui.base.web.SandWebActivity;
import com.sand.airdroidkid.common.ui.chatai.ChatAiWebActivity;
import com.sand.airdroidkid.common.ui.chatroom.ChatRoomActivity;
import com.sand.airdroidkid.common.ui.chatroom.ChatRoomSettingActivity;
import com.sand.airdroidkid.common.ui.chatroom.s1;
import com.sand.airdroidkid.common.ui.chatroom.search.ChatRoomSearchActivity;
import com.sand.airdroidkid.common.ui.debug.BaseServerStateListActivity;
import com.sand.airdroidkid.common.ui.debug.UploadLogToJiraActivity;
import com.sand.airdroidkid.common.ui.report.ReportFriendActivity;
import com.sand.airdroidkid.common.ui.update.BaseAppUpdateActivity;
import com.sand.airdroidkid.common.ui.update.BaseAppUpdateDownloadActivity;
import com.sand.airdroidkid.common.ui.voip.CallActivity;
import com.sand.airdroidkid.common.viewmodel.ChatRoomViewModel;
import com.sand.airdroidkid.common.viewmodel.d0;
import d9.c;
import dagger.k;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonAppComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@dagger.k
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001(J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020'H&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00072\u0006\u0010$\u001a\u000202H&¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00072\u0006\u0010$\u001a\u000205H&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00072\u0006\u0010$\u001a\u000208H&¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020;H&¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>H&¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020BH&¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020EH&¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020HH&¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020KH&¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020NH&¢\u0006\u0004\bO\u0010P¨\u0006QÀ\u0006\u0003"}, d2 = {"Lc9/b;", "", "Ld9/c$a;", "o", "()Ld9/c$a;", "Lcom/sand/airdroidkid/common/feedback/BaseSettingFeedbackActivity;", "activity", "", "h", "(Lcom/sand/airdroidkid/common/feedback/BaseSettingFeedbackActivity;)V", "Lorg/greenrobot/eventbus/c;", "d", "()Lorg/greenrobot/eventbus/c;", "Lcom/sand/airdroidkid/common/ui/debug/BaseServerStateListActivity;", "c", "(Lcom/sand/airdroidkid/common/ui/debug/BaseServerStateListActivity;)V", "Lcom/sand/airdroidkid/common/ui/debug/UploadLogToJiraActivity;", "l", "(Lcom/sand/airdroidkid/common/ui/debug/UploadLogToJiraActivity;)V", "Lcom/sand/airdroidkid/common/ui/base/web/SandWebActivity;", "j", "(Lcom/sand/airdroidkid/common/ui/base/web/SandWebActivity;)V", "Lcom/sand/airdroidkid/common/base/SandWebViewJavaScriptInterface;", "jsInterface", "k", "(Lcom/sand/airdroidkid/common/base/SandWebViewJavaScriptInterface;)V", "Lcom/sand/airdroidkid/common/ui/update/BaseAppUpdateActivity;", "r", "(Lcom/sand/airdroidkid/common/ui/update/BaseAppUpdateActivity;)V", "Lcom/sand/airdroidkid/common/ui/update/BaseAppUpdateDownloadActivity;", "i", "(Lcom/sand/airdroidkid/common/ui/update/BaseAppUpdateDownloadActivity;)V", "Lcom/sand/airdroidkid/common/ui/base/BaseAboutActivity;", "b", "(Lcom/sand/airdroidkid/common/ui/base/BaseAboutActivity;)V", "Lcom/sand/airdroidkid/common/viewmodel/g;", "viewModel", "q", "(Lcom/sand/airdroidkid/common/viewmodel/g;)V", "Lcom/sand/airdroidkid/common/ui/base/BaseActivity;", "a", "(Lcom/sand/airdroidkid/common/ui/base/BaseActivity;)V", "Lcom/sand/airdroidkid/common/components/d;", "aMapLocationManager", "g", "(Lcom/sand/airdroidkid/common/components/d;)V", "Lcom/sand/airdroidkid/common/components/GoogleLocationManager;", "googleLocationManager", "u", "(Lcom/sand/airdroidkid/common/components/GoogleLocationManager;)V", "Lcom/sand/airdroidkid/common/viewmodel/d0;", "n", "(Lcom/sand/airdroidkid/common/viewmodel/d0;)V", "Lcom/sand/airdroidkid/common/ui/chatai/ChatAiWebActivity;", "x", "(Lcom/sand/airdroidkid/common/ui/chatai/ChatAiWebActivity;)V", "Lcom/sand/airdroidkid/common/viewmodel/ChatRoomViewModel;", "m", "(Lcom/sand/airdroidkid/common/viewmodel/ChatRoomViewModel;)V", "Lcom/sand/airdroidkid/common/ui/chatroom/ChatRoomActivity;", "w", "(Lcom/sand/airdroidkid/common/ui/chatroom/ChatRoomActivity;)V", "Lcom/sand/airdroidkid/common/ui/chatroom/s1;", "fragment", "t", "(Lcom/sand/airdroidkid/common/ui/chatroom/s1;)V", "Lcom/sand/airdroidkid/common/ui/voip/CallActivity;", "p", "(Lcom/sand/airdroidkid/common/ui/voip/CallActivity;)V", "Lcom/sand/airdroidkid/common/ui/report/ReportFriendActivity;", "e", "(Lcom/sand/airdroidkid/common/ui/report/ReportFriendActivity;)V", "Lcom/sand/airdroidkid/common/ui/chatroom/search/ChatRoomSearchActivity;", "v", "(Lcom/sand/airdroidkid/common/ui/chatroom/search/ChatRoomSearchActivity;)V", "Lcom/sand/airdroidkid/common/ui/chatroom/ChatRoomSettingActivity;", "s", "(Lcom/sand/airdroidkid/common/ui/chatroom/ChatRoomSettingActivity;)V", "Lcom/sand/airdroidkid/common/settings/ClearCacheActivity;", "f", "(Lcom/sand/airdroidkid/common/settings/ClearCacheActivity;)V", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: CommonAppComponent.kt */
    @k.b
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lc9/b$a;", "", "Lc9/b;", "create", "()Lc9/b;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @qd.l
        b create();
    }

    void a(@qd.l BaseActivity baseActivity);

    void b(@qd.l BaseAboutActivity baseAboutActivity);

    void c(@qd.l BaseServerStateListActivity baseServerStateListActivity);

    @qd.l
    org.greenrobot.eventbus.c d();

    void e(@qd.l ReportFriendActivity reportFriendActivity);

    void f(@qd.l ClearCacheActivity clearCacheActivity);

    void g(@qd.l com.sand.airdroidkid.common.components.d dVar);

    void h(@qd.l BaseSettingFeedbackActivity baseSettingFeedbackActivity);

    void i(@qd.l BaseAppUpdateDownloadActivity baseAppUpdateDownloadActivity);

    void j(@qd.l SandWebActivity sandWebActivity);

    void k(@qd.l SandWebViewJavaScriptInterface sandWebViewJavaScriptInterface);

    void l(@qd.l UploadLogToJiraActivity uploadLogToJiraActivity);

    void m(@qd.l ChatRoomViewModel chatRoomViewModel);

    void n(@qd.l d0 d0Var);

    @qd.l
    c.a o();

    void p(@qd.l CallActivity callActivity);

    void q(@qd.l com.sand.airdroidkid.common.viewmodel.g gVar);

    void r(@qd.l BaseAppUpdateActivity baseAppUpdateActivity);

    void s(@qd.l ChatRoomSettingActivity chatRoomSettingActivity);

    void t(@qd.l s1 s1Var);

    void u(@qd.l GoogleLocationManager googleLocationManager);

    void v(@qd.l ChatRoomSearchActivity chatRoomSearchActivity);

    void w(@qd.l ChatRoomActivity chatRoomActivity);

    void x(@qd.l ChatAiWebActivity chatAiWebActivity);
}