.class public final LR0/c;
.super LK2/l;
.source "SourceFile"


# instance fields
.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Landroid/text/TextPaint;

.field public final synthetic e:LK2/l;

.field public final synthetic f:LR0/d;


# direct methods
.method public constructor <init>(LR0/d;Landroid/content/Context;Landroid/text/TextPaint;LK2/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR0/c;->f:LR0/d;

    iput-object p2, p0, LR0/c;->c:Landroid/content/Context;

    iput-object p3, p0, LR0/c;->d:Landroid/text/TextPaint;

    iput-object p4, p0, LR0/c;->e:LK2/l;

    return-void
.end method


# virtual methods
.method public final q0(I)V
    .locals 1

    iget-object v0, p0, LR0/c;->e:LK2/l;

    invoke-virtual {v0, p1}, LK2/l;->q0(I)V

    return-void
.end method

.method public final r0(Landroid/graphics/Typeface;Z)V
    .locals 3

    iget-object v0, p0, LR0/c;->d:Landroid/text/TextPaint;

    iget-object v1, p0, LR0/c;->f:LR0/d;

    iget-object v2, p0, LR0/c;->c:Landroid/content/Context;

    invoke-virtual {v1, v2, v0, p1}, LR0/d;->g(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    iget-object v0, p0, LR0/c;->e:LK2/l;

    invoke-virtual {v0, p1, p2}, LK2/l;->r0(Landroid/graphics/Typeface;Z)V

    return-void
.end method
