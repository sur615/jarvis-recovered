.class public final Lb/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# instance fields
.field public final synthetic a:Lk2/l;

.field public final synthetic b:Lk2/l;

.field public final synthetic c:Lk2/a;

.field public final synthetic d:Lk2/a;


# direct methods
.method public constructor <init>(Lk2/l;Lk2/l;Lk2/a;Lk2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/u;->a:Lk2/l;

    iput-object p2, p0, Lb/u;->b:Lk2/l;

    iput-object p3, p0, Lb/u;->c:Lk2/a;

    iput-object p4, p0, Lb/u;->d:Lk2/a;

    return-void
.end method


# virtual methods
.method public final onBackCancelled()V
    .locals 1

    iget-object v0, p0, Lb/u;->d:Lk2/a;

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final onBackInvoked()V
    .locals 1

    iget-object v0, p0, Lb/u;->c:Lk2/a;

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final onBackProgressed(Landroid/window/BackEvent;)V
    .locals 2

    const-string v0, "backEvent"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lb/u;->b:Lk2/l;

    new-instance v1, Lb/b;

    invoke-direct {v1, p1}, Lb/b;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onBackStarted(Landroid/window/BackEvent;)V
    .locals 2

    const-string v0, "backEvent"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lb/u;->a:Lk2/l;

    new-instance v1, Lb/b;

    invoke-direct {v1, p1}, Lb/b;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
