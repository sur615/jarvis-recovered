.class public final Lx2/i;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lx2/j;

.field public c:Ljava/lang/Object;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lx2/j;

.field public f:I


# direct methods
.method public constructor <init>(Lx2/j;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/i;->e:Lx2/j;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lx2/i;->d:Ljava/lang/Object;

    iget p1, p0, Lx2/i;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lx2/i;->f:I

    iget-object p1, p0, Lx2/i;->e:Lx2/j;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lx2/j;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
