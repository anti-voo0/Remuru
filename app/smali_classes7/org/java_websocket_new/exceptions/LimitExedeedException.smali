.class public Lorg/java_websocket_new/exceptions/LimitExedeedException;
.super Lorg/java_websocket_new/exceptions/InvalidDataException;
.source "LimitExedeedException.java"


# static fields
.field private static final c:J = 0x5fdf5a6688bc28a1L


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/16 v0, 0x3f1

    .line 1
    invoke-direct {p0, v0}, Lorg/java_websocket_new/exceptions/InvalidDataException;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    const/16 v0, 0x3f1

    .line 2
    invoke-direct {p0, v0, p1}, Lorg/java_websocket_new/exceptions/InvalidDataException;-><init>(ILjava/lang/String;)V

    return-void
.end method
