package de.greenrobot.dao.test;

import android.app.Application;
import android.app.Instrumentation;
import android.database.sqlite.SQLiteDatabase;
import android.test.AndroidTestCase;
import androidx.datastore.preferences.protobuf.o1;
import de.greenrobot.dao.DbUtils;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DbTest extends AndroidTestCase {
    public static final String DB_NAME = "greendao-unittest-db.temp";
    private Application application;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    protected SQLiteDatabase f96516db;
    protected final boolean inMemory;
    protected final Random random;

    public DbTest() {
        this(true);
    }

    public <T extends Application> T createApplication(Class<T> cls) {
        AndroidTestCase.assertNull("Application already created", this.application);
        try {
            T t10 = (T) Instrumentation.newApplication(cls, getContext());
            t10.onCreate();
            this.application = t10;
            return t10;
        } catch (Exception e10) {
            throw new RuntimeException(o1.a("Could not create application ", cls), e10);
        }
    }

    protected SQLiteDatabase createDatabase() {
        if (this.inMemory) {
            return SQLiteDatabase.create(null);
        }
        getContext().deleteDatabase("greendao-unittest-db.temp");
        return getContext().openOrCreateDatabase("greendao-unittest-db.temp", 0, null);
    }

    public <T extends Application> T getApplication() {
        AndroidTestCase.assertNotNull("Application not yet created", this.application);
        return (T) this.application;
    }

    protected void logTableDump(String str) {
        DbUtils.logTableDump(this.f96516db, str);
    }

    protected void setUp() throws Exception {
        super.setUp();
        this.f96516db = createDatabase();
    }

    protected void tearDown() throws Exception {
        if (this.application != null) {
            terminateApplication();
        }
        this.f96516db.close();
        if (!this.inMemory) {
            getContext().deleteDatabase("greendao-unittest-db.temp");
        }
        super.tearDown();
    }

    public void terminateApplication() {
        AndroidTestCase.assertNotNull("Application not yet created", this.application);
        this.application.onTerminate();
        this.application = null;
    }

    public DbTest(boolean z10) {
        this.inMemory = z10;
        this.random = new Random();
    }
}