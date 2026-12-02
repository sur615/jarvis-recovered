.class public final Lw2/b;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lv2/u;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lw2/c;

.field public e:I


# direct methods
.method public constructor <init>(Lw2/c;Ld2/c;)V
    .locals 0

    iput-object p1, p0, Lw2/b;->d:Lw2/c;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/b;->c:Ljava/lang/Object;

    iget p1, p0, Lw2/b;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/b;->e:I

    iget-object p1, p0, Lw2/b;->d:Lw2/c;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lw2/c;->a(Lv2/u;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
