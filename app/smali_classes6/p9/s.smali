.class public Lp9/s;
.super Lp9/a;
.source "SmsChangedEvent.java"


# instance fields
.field public id:J

.field public phone:Ljava/lang/String;

.field public status:I

.field public threadId:J

.field public type:I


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
    const-string v0, "sms_changed"

    .line 3
    return-object v0
.end method
