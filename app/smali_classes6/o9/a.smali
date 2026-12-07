.class public interface abstract Lo9/a;
.super Ljava/lang/Object;
.source "EventChannel.java"


# static fields
.field public static final a:I = 0x1

.field public static final b:I = 0x0

.field public static final c:I = 0x2

.field public static final d:I = 0x3


# virtual methods
.method public abstract a(Ljava/lang/String;)Z
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "heartBeat"
        }
    .end annotation
.end method

.method public abstract b([B)Z
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "bytes"
        }
    .end annotation
.end method

.method public abstract c(Ljava/lang/String;)Z
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "msg"
        }
    .end annotation
.end method

.method public abstract getType()I
.end method

.method public abstract isReady()Z
.end method
