.class public final Landroidx/lifecycle/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;
.implements Ljava/io/Closeable;


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Landroidx/lifecycle/V;

.field public d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/lifecycle/V;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/W;->b:Ljava/lang/String;

    iput-object p2, p0, Landroidx/lifecycle/W;->c:Landroidx/lifecycle/V;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 1

    sget-object v0, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, v0, :cond_0

    const/4 p2, 0x0

    iput-boolean p2, p0, Landroidx/lifecycle/W;->d:Z

    invoke-interface {p1}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    :cond_0
    return-void
.end method

.method public final b(Lm0/d;Landroidx/lifecycle/x;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lifecycle"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Landroidx/lifecycle/W;->d:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/lifecycle/W;->d:Z

    invoke-virtual {p2, p0}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    iget-object p2, p0, Landroidx/lifecycle/W;->c:Landroidx/lifecycle/V;

    iget-object v0, p0, Landroidx/lifecycle/W;->b:Ljava/lang/String;

    iget-object p2, p2, Landroidx/lifecycle/V;->e:Lm0/c;

    invoke-virtual {p1, v0, p2}, Lm0/d;->f(Ljava/lang/String;Lm0/c;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached to lifecycleOwner"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final close()V
    .locals 0

    return-void
.end method
