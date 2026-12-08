.class public Lcom/sand/airdroidkids/RemuruDiagHandler;
.super Ljava/lang/Object;
.implements Ljava/lang/UncaughtExceptionHandler;


# static fields
.field private static installed:Z

.field private static previous:Ljava/lang/Thread$UncaughtExceptionHandler;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static declared-synchronized install()V
    .locals 3

    sget-boolean v0, Lcom/sand/airdroidkids/RemuruDiagHandler;->installed:Z

    if-nez v0, :do_install

    return-void

    :do_install
    const/4 v0, 0x1

    sput-boolean v0, Lcom/sand/airdroidkids/RemuruDiagHandler;->installed:Z

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v1

    sput-object v1, Lcom/sand/airdroidkids/RemuruDiagHandler;->previous:Ljava/lang/Thread$UncaughtExceptionHandler;

    new-instance v2, Lcom/sand/airdroidkids/RemuruDiagHandler;

    invoke-direct {v2}, Lcom/sand/airdroidkids/RemuruDiagHandler;-><init>()V

    invoke-static {v2}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    return-void
.end method


# virtual methods
.method public uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 3

    :try_start_u
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "CRASH on thread "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CRASH"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_u
    .catch Ljava/lang/Throwable; {:try_start_u .. :try_end_u} :catch_u

    goto :delegate

    :catch_u
    move-exception v0

    :delegate
    sget-object v0, Lcom/sand/airdroidkids/RemuruDiagHandler;->previous:Ljava/lang/Thread$UncaughtExceptionHandler;

    if-eqz v0, :no_prev

    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void

    :no_prev
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    const/16 v0, 0xa

    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    return-void
.end method
