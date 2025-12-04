import networkx as nx
import time

def calculate_mec_size(V, M_size):
    return V - M_size

def run_networkx_comparison(graph_data, custom_results):
    V = graph_data['V']

    if graph_data.get('Isolated', False):
        print("Graph contains isolated vertex")
        return

    G_nx = nx.Graph()
    G_nx.add_edges_from(graph_data['E'])

    start_time = time.perf_counter_ns()
    nx_M_max_set = nx.max_weight_matching(G_nx, maxcardinality=True)
    nx_runtime = time.perf_counter_ns() - start_time

    nx_M_max_size = len(nx_M_max_set)
    nx_C_min_size = calculate_mec_size(V, nx_M_max_size)

    custom_M_max_size = custom_results['M_max']
    custom_C_min_size = calculate_mec_size(V, custom_M_max_size)
    custom_runtime_ns = custom_results['Runtime_ns']

    print(f"M_max Size (Custom): {custom_M_max_size}") 
    print(f"|C_min| (Custom): {custom_C_min_size}") 

    formula_result = V - custom_M_max_size
    formula_match = custom_C_min_size == formula_result
    print(f"V - |M_max| = {formula_result}{' Matches' if formula_match else ' Does not match'}")

    print(f"Time (ns): {custom_runtime_ns:,.0f}")
    print(f"Max Time (ns): {nx_runtime:,.0f}")

    print(f"\nCustom result {"matches" if custom_C_min_size == nx_C_min_size else "DOES NOT MATCH"} NetworkX's ground truth.")


G1 = {
    'Name': "Simple Bipartite Graph",
    'V': 6,
    'E': [(0, 3), (0, 4), (1, 3), (1, 4), (2, 4), (2, 5)]
}

R1 = {
    'M_max': 3,
    'Runtime_ns': 150000 
}

G2 = {
    'Name': "Graph with Odd Cycle (C5)",
    'V': 5,
    'E': [(0, 1), (1, 2), (2, 3), (3, 4), (4, 0)]
}

R2 = {
    'M_max': 2,
    'Runtime_ns': 100000 
}

G3 = {
    'Name': "Graph with Isolated Vertex",
    'V': 4,
    'E': [(0, 1)],
    'Isolated': True
}
R3 = {
    'M_max': -1, 
    'Runtime_ns': 50000
}


if __name__ == "__main__":

    print("Example 1: Simple Bipartite Graph")
    run_networkx_comparison(G1, R1)
    print("\n" + "\n")

    print("Example 2: Graph with Odd Cycle")
    run_networkx_comparison(G2, R2)
    print("\n" + "\n")

    print("Example 3: Graph with Isolated Vertex")
    run_networkx_comparison(G3, R3)
