use std::{
    collections::HashMap,
    io::{BufRead, BufReader, stdin},
};

fn main() {
    let mut br = BufReader::new(stdin());

    let mut line = String::new();
    br.read_line(&mut line).unwrap();
    let mut split = line.split_whitespace();
    let n = split.next().unwrap().parse().unwrap();
    let m = split.next().unwrap().parse().unwrap();
    let mut line = String::new();
    br.read_line(&mut line).unwrap();
    let mut split = line.split_whitespace();
    let mut c = Vec::new();
    for _ in 0..n {
        c.push(split.next().unwrap().parse().unwrap());
    }
    let mut a = Vec::new();
    let mut b = Vec::new();
    for _ in 0..n - 1 {
        let mut line = String::new();
        br.read_line(&mut line).unwrap();
        let mut split = line.split_whitespace();
        a.push(split.next().unwrap().parse().unwrap());
        b.push(split.next().unwrap().parse().unwrap());
    }
    let mut v = Vec::new();
    let mut k = Vec::new();
    for _ in 0..m {
        let mut line = String::new();
        br.read_line(&mut line).unwrap();
        let mut split = line.split_whitespace();
        v.push(split.next().unwrap().parse().unwrap());
        k.push(split.next().unwrap().parse().unwrap());
    }

    println!("{}", solve(&c, &a, &b, &v, &k));
}

fn solve(c: &[i32], a: &[usize], b: &[usize], v: &[usize], k: &[i32]) -> String {
    let n = c.len();
    let m = v.len();

    let mut adj_vecs = vec![Vec::new(); n];
    for i in 0..a.len() {
        adj_vecs[a[i] - 1].push(b[i] - 1);
        adj_vecs[b[i] - 1].push(a[i] - 1);
    }

    let mut node_to_query_indices = HashMap::new();
    for i in 0..m {
        node_to_query_indices
            .entry(v[i] - 1)
            .or_insert_with(Vec::new);

        node_to_query_indices.get_mut(&(v[i] - 1)).unwrap().push(i);
    }

    let mut color_nums = vec![0; m];
    search(
        &mut color_nums,
        c,
        k,
        &adj_vecs,
        &node_to_query_indices,
        usize::MAX,
        0,
    );

    color_nums
        .iter()
        .map(|x| x.to_string())
        .collect::<Vec<_>>()
        .join("\n")
}

fn search(
    color_nums: &mut [i32],
    c: &[i32],
    k: &[i32],
    adj_vecs: &[Vec<usize>],
    node_to_query_indices: &HashMap<usize, Vec<usize>>,
    parent: usize,
    node: usize,
) -> Outcome {
    let mut result = Outcome::new(c[node]);

    for &adj in &adj_vecs[node] {
        if adj != parent {
            result = Outcome::merge(
                result,
                search(color_nums, c, k, adj_vecs, node_to_query_indices, node, adj),
            );
        }
    }

    if node_to_query_indices.contains_key(&node) {
        for &query_index in node_to_query_indices.get(&node).unwrap() {
            color_nums[query_index] = result.fenwick_tree.compute_prefix_sum(FenwickTree::SIZE)
                - result.fenwick_tree.compute_prefix_sum(k[query_index] - 1);
        }
    }

    result
}

struct Outcome {
    subtree_size: i32,
    color_to_count: HashMap<i32, i32>,
    fenwick_tree: FenwickTree,
}

impl Outcome {
    fn new(color: i32) -> Self {
        let mut fenwick_tree = FenwickTree::new();
        fenwick_tree.add(1, 1);

        Self {
            subtree_size: 1,
            color_to_count: HashMap::from([(color, 1)]),
            fenwick_tree,
        }
    }

    fn merge(mut o1: Outcome, o2: Outcome) -> Self {
        if o1.subtree_size < o2.subtree_size {
            return Self::merge(o2, o1);
        }

        o1.subtree_size += o2.subtree_size;

        for &color in o2.color_to_count.keys() {
            let old_count = o1.color_to_count.get(&color).copied().unwrap_or(0);
            let new_count = old_count + o2.color_to_count[&color];

            o1.color_to_count.insert(color, new_count);

            if old_count != 0 {
                o1.fenwick_tree.add(old_count, -1);
            }
            o1.fenwick_tree.add(new_count, 1);
        }

        o1
    }
}

struct FenwickTree {
    map: HashMap<i32, i32>,
}

#[allow(dead_code)]
impl FenwickTree {
    const SIZE: i32 = 100000;

    fn new() -> Self {
        Self {
            map: HashMap::new(),
        }
    }

    fn add(&mut self, mut pos: i32, delta: i32) {
        while pos <= Self::SIZE {
            self.map
                .entry(pos)
                .and_modify(|value| *value += delta)
                .or_insert(delta);
            pos += pos & -pos;
        }
    }

    fn compute_prefix_sum(&self, mut pos: i32) -> i32 {
        let mut result = 0;
        while pos != 0 {
            result += self.map.get(&pos).copied().unwrap_or(0);
            pos -= pos & -pos;
        }

        result
    }
}
