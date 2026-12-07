.class public Ll9/a;
.super Lcom/sand/common/Jsonable;
.source "AppUpdateResponse.java"


# instance fields
.field public app_ver:I

.field public app_ver_open:Ljava/lang/String;

.field public check_code:Ljava/lang/String;

.field public need_update:Z

.field public update_from_url:Z

.field public url_download:Ljava/lang/String;

.field public url_updatelog:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/sand/common/Jsonable;-><init>()V

    .line 4
    return-void
.end method
