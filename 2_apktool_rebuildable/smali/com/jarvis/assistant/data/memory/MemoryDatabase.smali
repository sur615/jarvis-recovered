.class public abstract Lcom/jarvis/assistant/data/memory/MemoryDatabase;
.super Landroidx/room/RoomDatabase;
.source "SourceFile"


# annotations
.annotation build Landroidx/room/Database;
    entities = {
        LI1/j;
    }
    exportSchema = false
    version = 0x1
.end annotation


# static fields
.field public static final a:LI1/h;

.field public static volatile b:Lcom/jarvis/assistant/data/memory/MemoryDatabase;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LI1/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/jarvis/assistant/data/memory/MemoryDatabase;->a:LI1/h;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/room/RoomDatabase;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()LI1/g;
.end method
