# 編譯器設計課程專案 (Compiler Design Course Project)

> 從零到一實現完整的編譯器：詞法分析 → 語法分析 → 程式碼生成

## 🚀 專案概述

這是編譯器設計課程循序漸進的專案，完整實現了一個自訂**Rose語言的編譯器**。專案分為三個階段，每個階段都是下一個階段的基礎：

1. **Project 1**: 詞法分析器 (Lexical Analyzer)
2. **Project 2**: 語法分析器與語法樹 (Parser & AST Generator)  
3. **Project 3**: 程式碼生成器 (MIPS Code Generator)

### Rose語言特色

Rose是一種自訂程式語言，支援：
- 變數宣告與賦值
- 算術運算 (`+`, `-`, `*`, `/`, `%`)
- 邏輯運算 (`&&`, `||`, `!`)
- 比較運算 (`=`, `<>`, `>`, `>=`, `<`, `<=`)
- 控制結構 (`if-else`, `for` 迴圈)
- 輸入輸出 (`read`, `write`)
- 註解支援 (`//`)

### 範例程式

```rose
// A program to sum 1 to N
procedure is
  declare
    N: integer;
    S: integer;
    I: integer;
begin
    read N;
    if N < 0 then
        write -1;
        exit;
    else
        S := 0;
    end if;
    for I in 1..N loop
        S := S + I;
    end for;
    write S;
end;
```

## 📁 專案結構

```
compiler-design/
├── Project1-LexicalAnalyzer/     # 詞法分析器
├── Project2-Parser/             # 語法分析器與語法樹
├── Project3-CodeGenerator/       # 程式碼生成器
├── samples/                     # 範例程式
└── docs/                        # 文件說明
```

## 🛠️ 技術棧

- **語言**: Java, ANTLR4
- **目標平台**: MIPS Assembly
- **開發工具**: IntelliJ IDEA/Eclipse, ANTLR4 Plugin
- **測試**: ANTLR4 TestRig, MARS Simulator

## 📚 專案詳情

### Project 1: 詞法分析器
- 🎯 **目標**: 實現詞法分析器，將程式碼切分為語言標記(tokens)
- 🔧 **技術**: ANTLR4語法定義
- 📝 **特色**: 支援保留字、運算子、變數識別符、註解等

### Project 2: 語法分析器
- 🎯 **目標**: 實現語法分析器和抽象語法樹(AST)建立
- 🔧 **技術**: ANTLR4 Parser生成器
- 📝 **特色**: 支援表達式、控制結構、語法錯誤處理

### Project 3: 程式碼生成器
- 🎯 **目標**: 將AST轉換為MIPS組合語言
- 🔧 **技術**: 語法樹遍歷、指令選擇、暫存器分配
- 📝 **特色**: 支援變數管理、標籤生成、最佳化

## 🚀 快速開始

### 環境需求
- Java (JDK 8+)
- ANTLR4 Runtime
- MARS Simulator (用於執行生成的組合語言)

### 編譯與執行

1. **編譯詞法分析器**
```bash
cd Project1-LexicalAnalyzer
antlr4 Rose.g4
javac Rose*.java
```

2. **執行語法分析**
```bash
cd Project2-Parser
java Main sample.rose
```

3. **生成組合語言**
```bash
cd Project3-CodeGenerator
java Main sample.rose
# 輸出: output.asm
```

4. **執行組合語言**
```bash
mars output.asm
```

## 📊 執行成果

### Project 1: 詞法分析
```
輸入: S := S + I;
輸出: [ID(S), ASSIGN(:=), ID(S), ADD(+), ID(I), SEMI(;)]
```

### Project 2: 語法樹
```
Program
├── Variables
│   └── S: integer
└── Statements
    ├── Assignment: S := 0
    ├── Assignment: S := S + I
    └── Write: S
```

### Project 3: MIPS碼
```assembly
    .data
S:  .word   0
I:  .word   0

    .text
main:
    # S := 0
    li  $t0, 0
    la  $t1, S
    sw  $t0, 0($t1)
    
    # S := S + I  
    la  $t0, S
    lw  $t0, 0($t0)
    la  $t1, I
    lw  $t1, 0($t1)
    add $t0, $t0, $t1
    # ...更多指令
```
