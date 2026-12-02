.class public final Lw2/i;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lw2/j;

.field public synthetic c:Ljava/lang/Object;

.field public d:I

.field public final synthetic e:Lw2/j;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lw2/j;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lw2/i;->e:Lw2/j;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/i;->c:Ljava/lang/Object;

    iget p1, p0, Lw2/i;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/i;->d:I

    iget-object p1, p0, Lw2/i;->e:Lw2/j;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lw2/j;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
