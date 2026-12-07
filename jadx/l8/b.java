package l8;

import de.mindpipe.android.logging.log4j.LogCatAppender;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.apache.log4j.RollingFileAppender;
import org.webrtc.ContextUtils;
import qd.l;

/* JADX INFO: compiled from: Log4jUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, d2 = {"Ll8/b;", "", "<init>", "()V", "", "name", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/String;)Lorg/apache/log4j/Logger;", "fileName", "Lorg/apache/log4j/RollingFileAppender;", "a", "(Ljava/lang/String;)Lorg/apache/log4j/RollingFileAppender;", "c", "Ljava/lang/String;", "LOG4J_FILE_PATTERN", "", "I", "LOG4J_FILE_MAX_COUNT", "", "d", "J", "LOG4J_FILE_MAX_SIZE", "e", "LOG4J_PEER_CONNECTION_FILE_NAME", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f111206c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f111207d = 5242880;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f111205b = "%d - [%-6p-%c] - %m%n";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final String f111208e = "PeerConnection.log";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f111204a = new b();

    private b() {
    }

    private final RollingFileAppender a(String str) {
        RollingFileAppender rollingFileAppender = new RollingFileAppender();
        PatternLayout patternLayout = new PatternLayout();
        patternLayout.setConversionPattern("%d - [%-6p-%c] - %m%n");
        rollingFileAppender.setLayout(patternLayout);
        rollingFileAppender.setFile(new File(ContextUtils.getApplicationContext().getExternalFilesDir(null), str).getAbsolutePath());
        rollingFileAppender.setMaxBackupIndex(2);
        rollingFileAppender.setMaximumFileSize(5242880L);
        rollingFileAppender.setEncoding("UTF-8");
        rollingFileAppender.setAppend(true);
        rollingFileAppender.activateOptions();
        return rollingFileAppender;
    }

    private final Logger b(String str) {
        Logger logger = Logger.getLogger(str);
        logger.removeAllAppenders();
        logger.setLevel(Level.ALL);
        logger.setAdditivity(false);
        logger.addAppender(new LogCatAppender());
        return logger;
    }

    @l
    public final Logger c(@l String name) {
        Intrinsics.p(name, "name");
        Logger loggerB = b(name);
        loggerB.addAppender(f111204a.a("PeerConnection.log"));
        return loggerB;
    }
}