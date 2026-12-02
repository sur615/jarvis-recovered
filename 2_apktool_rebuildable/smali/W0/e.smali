.class public final LW0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/p;


# instance fields
.field public final synthetic b:LW0/i;


# direct methods
.method public synthetic constructor <init>(LW0/i;)V
    .locals 0

    iput-object p1, p0, LW0/e;->b:LW0/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .locals 1

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    iget-object p1, p0, LW0/e;->b:LW0/i;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LW0/i;->a(I)V

    return-void
.end method

.method public f(Landroid/view/View;LP/v0;)LP/v0;
    .locals 1

    invoke-virtual {p2}, LP/v0;->a()I

    move-result p1

    iget-object v0, p0, LW0/e;->b:LW0/i;

    iput p1, v0, LW0/i;->n:I

    invoke-virtual {p2}, LP/v0;->b()I

    move-result p1

    iput p1, v0, LW0/i;->o:I

    invoke-virtual {p2}, LP/v0;->c()I

    move-result p1

    iput p1, v0, LW0/i;->p:I

    invoke-virtual {v0}, LW0/i;->f()V

    return-object p2
.end method
