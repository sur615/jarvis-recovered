.class public abstract Landroidx/lifecycle/C;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final b:Landroidx/lifecycle/F;

.field public c:Z

.field public d:I

.field public final synthetic e:Landroidx/lifecycle/D;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/D;Landroidx/lifecycle/F;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/C;->e:Landroidx/lifecycle/D;

    const/4 p1, -0x1

    iput p1, p0, Landroidx/lifecycle/C;->d:I

    iput-object p2, p0, Landroidx/lifecycle/C;->b:Landroidx/lifecycle/F;

    return-void
.end method


# virtual methods
.method public final b(Z)V
    .locals 1

    iget-boolean v0, p0, Landroidx/lifecycle/C;->c:Z

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/lifecycle/C;->c:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    :goto_0
    iget-object v0, p0, Landroidx/lifecycle/C;->e:Landroidx/lifecycle/D;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/D;->changeActiveCounter(I)V

    iget-boolean p1, p0, Landroidx/lifecycle/C;->c:Z

    if-eqz p1, :cond_2

    invoke-virtual {v0, p0}, Landroidx/lifecycle/D;->dispatchingValue(Landroidx/lifecycle/C;)V

    :cond_2
    return-void
.end method

.method public c()V
    .locals 0

    return-void
.end method

.method public d(Landroidx/lifecycle/v;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public abstract e()Z
.end method
