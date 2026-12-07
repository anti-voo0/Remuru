.class public interface abstract annotation Lcd/g;
.super Ljava/lang/Object;
.source "Unsigned.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/e;
    typeKinds = {
        .enum Lnd/h0;->CHAR:Lnd/h0;
    }
    types = {
        Ljava/lang/Character;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lcd/f;
    }
.end annotation

.annotation runtime Lnd/k0;
    typeKinds = {
        .enum Lnd/h0;->CHAR:Lnd/h0;
    }
    types = {
        Ljava/lang/Character;
    }
.end annotation
