.class public Lp9/t;
.super Lp9/a;
.source "SmsReceivedEvent.java"


# instance fields
.field public body:Ljava/lang/String;

.field public df:Ljava/lang/String;

.field public displayadd:Ljava/lang/String;

.field public icon:Ljava/lang/String;

.field public id:J

.field public phone:Ljava/lang/String;

.field public threadId:J

.field public time:J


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
    const-string v0, "sms_received"

    .line 3
    return-object v0
.end method
