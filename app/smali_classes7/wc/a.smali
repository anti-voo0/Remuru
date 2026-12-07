.class public interface abstract annotation Lwc/a;
.super Ljava/lang/Object;
.source "CreatesMustCallFor.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lwc/a;
        value = "this"
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwc/a$a;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Repeatable;
    value = Lwc/a$a;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/p;
.end annotation


# virtual methods
.method public abstract value()Ljava/lang/String;
    .annotation runtime Lnd/r;
    .end annotation
.end method
