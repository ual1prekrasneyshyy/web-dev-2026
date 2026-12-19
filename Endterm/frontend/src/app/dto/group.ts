export interface Group {
    groupId: number;
    groupName: string;
    averageGpa: number;
    students: string[];
    courses: string[];
}

export interface SaveGroup {
    groupName: string;
}
