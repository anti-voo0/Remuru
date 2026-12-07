.class public Lp9/k;
.super Lp9/a;
.source "FlashUploadResponseEvent.java"


# instance fields
.field public apkid:Ljava/lang/String;

.field public request_id:Ljava/lang/String;

.field public result:I

.field public save_path:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "request_id",
            "apkid",
            "result",
            "save_path"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lp9/a;-><init>()V

    .line 4
    iput-object p1, p0, Lp9/k;->request_id:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lp9/k;->apkid:Ljava/lang/String;

    .line 8
    iput p3, p0, Lp9/k;->result:I

    .line 10
    iput-object p4, p0, Lp9/k;->save_path:Ljava/lang/String;

    .line 12
    return-void
.end method


# virtual methods
.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "flash_upload_response"

    .line 3
    return-object v0
.end method
