.class public Lp9/u;
.super Lp9/a;
.source "SmsSendResultEvent.java"


# static fields
.field public static final RESULT_FAIL:I = 0x0

.field public static final RESULT_OK:I = 0x1


# instance fields
.field public id:J

.field public phone:Ljava/lang/String;

.field public result:I

.field public threadId:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lp9/a;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lp9/u;->result:I

    .line 7
    return-void
.end method


# virtual methods
.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "sms_sendresult"

    .line 3
    return-object v0
.end method
