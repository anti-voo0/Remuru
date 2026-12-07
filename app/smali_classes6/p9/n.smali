.class public Lp9/n;
.super Lp9/a;
.source "InstallEvent.java"


# instance fields
.field public apkid:Ljava/lang/String;

.field public apkname:Ljava/lang/String;

.field public date:Ljava/lang/String;

.field public operat:I

.field public size:Ljava/lang/String;

.field public vname:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lp9/a;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "install"

    .line 3
    return-object v0
.end method
