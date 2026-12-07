.class public interface abstract annotation Lvc/l;
.super Ljava/lang/Object;
.source "NewObject.java"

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

.annotation runtime Lnd/b0;
    value = {
        .enum Lnd/s;->STRING:Lnd/s;,
        .enum Lnd/s;->PRIMITIVE:Lnd/s;
    }
.end annotation

.annotation runtime Lnd/e;
    value = {
        .enum Lnd/i0;->CONSTRUCTOR_RESULT:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lvc/d;,
        Lvc/c;
    }
.end annotation

.annotation runtime Lnd/g0;
    value = {
        .enum Lnd/i0;->EXPLICIT_LOWER_BOUND:Lnd/i0;,
        .enum Lnd/i0;->EXPLICIT_UPPER_BOUND:Lnd/i0;
    }
.end annotation
