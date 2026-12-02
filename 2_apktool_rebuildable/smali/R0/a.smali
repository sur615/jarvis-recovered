.class public final LR0/a;
.super LK2/l;
.source "SourceFile"


# instance fields
.field public final c:Landroid/graphics/Typeface;

.field public final d:LB/a;

.field public e:Z


# direct methods
.method public constructor <init>(LB/a;Landroid/graphics/Typeface;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LR0/a;->c:Landroid/graphics/Typeface;

    iput-object p1, p0, LR0/a;->d:LB/a;

    return-void
.end method


# virtual methods
.method public final q0(I)V
    .locals 1

    iget-boolean p1, p0, LR0/a;->e:Z

    if-nez p1, :cond_0

    iget-object p1, p0, LR0/a;->d:LB/a;

    iget-object p1, p1, LB/a;->c:Ljava/lang/Object;

    check-cast p1, LO0/b;

    iget-object v0, p0, LR0/a;->c:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, LO0/b;->j(Landroid/graphics/Typeface;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LO0/b;->h(Z)V

    :cond_0
    return-void
.end method

.method public final r0(Landroid/graphics/Typeface;Z)V
    .locals 0

    iget-boolean p2, p0, LR0/a;->e:Z

    if-nez p2, :cond_0

    iget-object p2, p0, LR0/a;->d:LB/a;

    iget-object p2, p2, LB/a;->c:Ljava/lang/Object;

    check-cast p2, LO0/b;

    invoke-virtual {p2, p1}, LO0/b;->j(Landroid/graphics/Typeface;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, LO0/b;->h(Z)V

    :cond_0
    return-void
.end method
