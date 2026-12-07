.class public Lp9/i;
.super Lp9/a;
.source "CreateChannelEvent.java"


# static fields
.field public static final RESULT_FAIL:Ljava/lang/String;

.field public static final RESULT_OK:Ljava/lang/String;


# instance fields
.field public channelid:Ljava/lang/String;

.field public result:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ok"

    sput-object v0, Lp9/i;->RESULT_OK:Ljava/lang/String;

    const-string v0, "err"

    sput-object v0, Lp9/i;->RESULT_FAIL:Ljava/lang/String;

    return-void
.end method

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
    const-string v0, "createchannel"

    .line 3
    return-object v0
.end method
